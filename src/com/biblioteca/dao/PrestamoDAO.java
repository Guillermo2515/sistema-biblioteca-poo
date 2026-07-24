package com.biblioteca.dao;

import com.biblioteca.conexion.ConexionBD;
import com.biblioteca.modelo.Prestamo;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO implements GenericDAO<Prestamo> {

    private final Connection con;

    public PrestamoDAO() {
        this.con = ConexionBD.getInstancia().getConexion();
    }

    @Override
    public boolean insertar(Prestamo p) {
        String sql = "INSERT INTO prestamos "
                + "(id_material, id_usuario, titulo_material, nombre_usuario, fecha_prestamo, "
                + "fecha_devolucion_esperada, fecha_devolucion_real, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getIdMaterial());
            ps.setInt(2, p.getIdUsuario());
            ps.setString(3, p.getTituloMaterial());
            ps.setString(4, p.getNombreUsuario());
            ps.setDate(5, Date.valueOf(p.getFechaPrestamo()));
            ps.setDate(6, Date.valueOf(p.getFechaDevolucionEsperada()));
            ps.setDate(7, p.getFechaDevolucionReal() != null ? Date.valueOf(p.getFechaDevolucionReal()) : null);
            ps.setString(8, p.getEstado());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) p.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean actualizar(Prestamo p) {
        String sql = "UPDATE prestamos SET fecha_devolucion_real=?, estado=? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, p.getFechaDevolucionReal() != null ? Date.valueOf(p.getFechaDevolucionReal()) : null);
            ps.setString(2, p.getEstado());
            ps.setInt(3, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM prestamos WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Prestamo buscarPorId(int id) {
        String sql = "SELECT * FROM prestamos WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Prestamo> listarTodos() {
        List<Prestamo> lista = new ArrayList<>();
        String sql = "SELECT * FROM prestamos ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    private Prestamo mapear(ResultSet rs) throws SQLException {
        Date fReal = rs.getDate("fecha_devolucion_real");
        return new Prestamo(
                rs.getInt("id"),
                rs.getInt("id_material"),
                rs.getInt("id_usuario"),
                rs.getString("titulo_material"),
                rs.getString("nombre_usuario"),
                rs.getDate("fecha_prestamo").toLocalDate(),
                rs.getDate("fecha_devolucion_esperada").toLocalDate(),
                fReal != null ? fReal.toLocalDate() : null,
                rs.getString("estado")
        );
    }
}
