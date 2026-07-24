package com.biblioteca.dao;

import com.biblioteca.conexion.ConexionBD;
import com.biblioteca.interfaces.Buscable;
import com.biblioteca.modelo.DVD;
import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.Material;
import com.biblioteca.modelo.Revista;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaterialDAO implements GenericDAO<Material>, Buscable<Material> {

    private final Connection con;

    public MaterialDAO() {
        this.con = ConexionBD.getInstancia().getConexion();
    }

    @Override
    public boolean insertar(Material m) {
        String sql = "INSERT INTO materiales "
                + "(codigo, titulo, anio_publicacion, cantidad_total, cantidad_disponible, tipo, detalle_json) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getCodigo());
            ps.setString(2, m.getTitulo());
            ps.setInt(3, m.getAnioPublicacion());
            ps.setInt(4, m.getCantidadTotal());
            ps.setInt(5, m.getCantidadDisponible());
            ps.setString(6, m.obtenerTipo());
            ps.setString(7, m.obtenerDetalleEspecifico());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) m.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean actualizar(Material m) {
        String sql = "UPDATE materiales SET codigo=?, titulo=?, anio_publicacion=?, "
                + "cantidad_total=?, cantidad_disponible=? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getCodigo());
            ps.setString(2, m.getTitulo());
            ps.setInt(3, m.getAnioPublicacion());
            ps.setInt(4, m.getCantidadTotal());
            ps.setInt(5, m.getCantidadDisponible());
            ps.setInt(6, m.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM materiales WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Material buscarPorId(int id) {
        String sql = "SELECT * FROM materiales WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapearGenerico(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Material> listarTodos() {
        List<Material> lista = new ArrayList<>();
        String sql = "SELECT * FROM materiales ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearGenerico(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public List<Material> buscarPorCoincidencia(String texto) {
        List<Material> lista = new ArrayList<>();
        String sql = "SELECT * FROM materiales WHERE titulo LIKE ? OR codigo LIKE ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapearGenerico(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Como en la tabla los materiales se guardan de forma simplificada
     * (columna "tipo" + "detalle_json" como texto libre), reconstruimos
     * un objeto genérico según el tipo. Esto demuestra POLIMORFISMO
     * también en la capa de persistencia.
     */
    private Material mapearGenerico(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo");
        int id = rs.getInt("id");
        String codigo = rs.getString("codigo");
        String titulo = rs.getString("titulo");
        int anio = rs.getInt("anio_publicacion");
        int total = rs.getInt("cantidad_total");
        int disponible = rs.getInt("cantidad_disponible");

        Material m;
        switch (tipo) {
            case "LIBRO":
                m = new Libro(id, codigo, titulo, anio, total, "N/D", "N/D", "N/D");
                break;
            case "REVISTA":
                m = new Revista(id, codigo, titulo, anio, total, 1, "N/D");
                break;
            case "DVD":
                m = new DVD(id, codigo, titulo, anio, total, 0, "N/D");
                break;
            default:
                throw new IllegalStateException("Tipo de material desconocido: " + tipo);
        }
        m.setCantidadDisponible(disponible);
        return m;
    }
}
