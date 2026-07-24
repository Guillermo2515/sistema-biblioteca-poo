package com.biblioteca.servicio;

import com.biblioteca.dao.MaterialDAO;
import com.biblioteca.dao.PrestamoDAO;
import com.biblioteca.dao.UsuarioDAO;
import com.biblioteca.modelo.Material;
import com.biblioteca.modelo.Prestamo;
import com.biblioteca.modelo.Usuario;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Capa de servicio: contiene la lógica de negocio del sistema.
 * Aquí se demuestra el uso de COLECCIONES, EXPRESIONES LAMBDA y STREAMS
 * para procesar la información obtenida desde los DAO.
 */
public class BibliotecaService {

    private final MaterialDAO materialDAO = new MaterialDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final PrestamoDAO prestamoDAO = new PrestamoDAO();

    /**
     * Registra un préstamo validando reglas de negocio:
     * - El material debe estar disponible.
     * - El usuario no debe haber superado su límite de préstamos activos.
     */
    public String registrarPrestamo(int idMaterial, int idUsuario) {
        Material material = materialDAO.buscarPorId(idMaterial);
        Usuario usuario = usuarioDAO.buscarPorId(idUsuario);

        if (material == null || usuario == null) {
            return "Material o usuario no encontrado.";
        }
        if (!material.estaDisponible()) {
            return "El material '" + material.getTitulo() + "' no tiene ejemplares disponibles.";
        }

        long prestamosActivos = contarPrestamosActivos(idUsuario);
        if (prestamosActivos >= usuario.obtenerLimitePrestamos()) {
            return "El usuario alcanzó su límite de préstamos (" + usuario.obtenerLimitePrestamos() + ").";
        }

        material.prestar();
        materialDAO.actualizar(material);

        Prestamo nuevo = new Prestamo(0, idMaterial, idUsuario, material.getTitulo(), usuario.getNombre(),
                LocalDate.now(), LocalDate.now().plusDays(material.obtenerDiasPrestamo()), null, "ACTIVO");
        prestamoDAO.insertar(nuevo);

        return "Préstamo registrado con éxito. Vence: " + nuevo.getFechaDevolucionEsperada();
    }

    public String registrarDevolucion(int idPrestamo) {
        Prestamo prestamo = prestamoDAO.buscarPorId(idPrestamo);
        if (prestamo == null) return "Préstamo no encontrado.";

        prestamo.setFechaDevolucionReal(LocalDate.now());
        prestamo.setEstado("DEVUELTO");
        prestamoDAO.actualizar(prestamo);

        Material material = materialDAO.buscarPorId(prestamo.getIdMaterial());
        if (material != null) {
            material.devolver();
            materialDAO.actualizar(material);
        }
        return "Devolución registrada correctamente.";
    }

    // ---- Ejemplos de STREAMS + LAMBDAS para reportes ----

    /** Cuenta cuántos préstamos activos tiene un usuario (lambda + filter). */
    public long contarPrestamosActivos(int idUsuario) {
        return prestamoDAO.listarTodos().stream()
                .filter(p -> p.getIdUsuario() == idUsuario)
                .filter(p -> "ACTIVO".equals(p.getEstado()))
                .count();
    }

    /** Lista los préstamos vencidos usando lambda como predicado. */
    public List<Prestamo> obtenerPrestamosVencidos() {
        return prestamoDAO.listarTodos().stream()
                .filter(Prestamo::estaVencido)
                .collect(Collectors.toList());
    }

    /** Agrupa materiales por tipo (LIBRO, REVISTA, DVD) usando Collectors.groupingBy. */
    public Map<String, List<Material>> agruparMaterialesPorTipo() {
        return materialDAO.listarTodos().stream()
                .collect(Collectors.groupingBy(Material::obtenerTipo));
    }

    /** Cuenta cuántos materiales disponibles hay por tipo. */
    public Map<String, Long> contarDisponiblesPorTipo() {
        return materialDAO.listarTodos().stream()
                .filter(Material::estaDisponible)
                .collect(Collectors.groupingBy(Material::obtenerTipo, Collectors.counting()));
    }

    /** Top 5 materiales más antiguos, ordenados con Comparator + lambda. */
    public List<Material> materialesMasAntiguos(int cantidad) {
        return materialDAO.listarTodos().stream()
                .sorted(Comparator.comparingInt(Material::getAnioPublicacion))
                .limit(cantidad)
                .collect(Collectors.toList());
    }

    public MaterialDAO getMaterialDAO() { return materialDAO; }
    public UsuarioDAO getUsuarioDAO() { return usuarioDAO; }
    public PrestamoDAO getPrestamoDAO() { return prestamoDAO; }
}
