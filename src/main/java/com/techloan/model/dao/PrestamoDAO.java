package com.techloan.model.dao;

import com.techloan.conexion.ConexionBD;
import com.techloan.model.dto.PrestamoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO {

    public List<PrestamoDTO> listarPrestamos() {
        List<PrestamoDTO> lista = new ArrayList<>();
        String sql = "SELECT p.id, p.equipo_id, p.empleado_id, p.fecha_prestamo, "
                + "p.fecha_devolucion_prevista, p.fecha_devolucion_real, "
                + "p.estado_devolucion, p.observaciones, "
                + "eq.codigo_interno, CONCAT(eq.marca, ' ', eq.modelo) AS desc_equipo, "
                + "CONCAT(em.nombres, ' ', em.apellidos) AS nombre_emp "
                + "FROM prestamo p "
                + "INNER JOIN equipo eq ON p.equipo_id = eq.id "
                + "INNER JOIN empleado em ON p.empleado_id = em.id "
                + "ORDER BY p.id DESC";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PrestamoDTO p = new PrestamoDTO();
                p.setId(rs.getInt("id"));
                p.setEquipoId(rs.getInt("equipo_id"));
                p.setEmpleadoId(rs.getInt("empleado_id"));
                p.setFechaPrestamo(rs.getTimestamp("fecha_prestamo"));
                p.setFechaDevolucionPrevista(rs.getDate("fecha_devolucion_prevista"));
                p.setFechaDevolucionReal(rs.getTimestamp("fecha_devolucion_real"));
                p.setEstadoDevolucion(rs.getString("estado_devolucion"));
                p.setObservaciones(rs.getString("observaciones"));
                p.setCodigoEquipo(rs.getString("codigo_interno"));
                p.setDescripcionEquipo(rs.getString("desc_equipo"));
                p.setNombreEmpleado(rs.getString("nombre_emp"));
                lista.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar préstamos: " + e.getMessage(), e);
        }
        return lista;
    }

    public PrestamoDTO obtenerPorId(int id) {
        String sql = "SELECT p.id, p.equipo_id, p.empleado_id, p.fecha_prestamo, "
                + "p.fecha_devolucion_prevista, p.fecha_devolucion_real, "
                + "p.estado_devolucion, p.observaciones, "
                + "eq.codigo_interno, CONCAT(eq.marca, ' ', eq.modelo) AS desc_equipo, "
                + "CONCAT(em.nombres, ' ', em.apellidos) AS nombre_emp "
                + "FROM prestamo p "
                + "INNER JOIN equipo eq ON p.equipo_id = eq.id "
                + "INNER JOIN empleado em ON p.empleado_id = em.id "
                + "WHERE p.id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PrestamoDTO p = new PrestamoDTO();
                    p.setId(rs.getInt("id"));
                    p.setEquipoId(rs.getInt("equipo_id"));
                    p.setEmpleadoId(rs.getInt("empleado_id"));
                    p.setFechaPrestamo(rs.getTimestamp("fecha_prestamo"));
                    p.setFechaDevolucionPrevista(rs.getDate("fecha_devolucion_prevista"));
                    p.setFechaDevolucionReal(rs.getTimestamp("fecha_devolucion_real"));
                    p.setEstadoDevolucion(rs.getString("estado_devolucion"));
                    p.setObservaciones(rs.getString("observaciones"));
                    p.setCodigoEquipo(rs.getString("codigo_interno"));
                    p.setDescripcionEquipo(rs.getString("desc_equipo"));
                    p.setNombreEmpleado(rs.getString("nombre_emp"));
                    return p;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener préstamo por ID: " + e.getMessage(), e);
        }
        return null;
    }

    public void registrarPrestamo(PrestamoDTO prestamo) {
        String sqlEstadoEquipo = "SELECT estado FROM equipo WHERE id = ?";
        String sqlInsert = "INSERT INTO prestamo (equipo_id, empleado_id, fecha_devolucion_prevista, estado_devolucion, observaciones) "
                + "VALUES (?, ?, ?, 'Activo', ?)";
        String sqlUpdateEquipo = "UPDATE equipo SET estado = 'Prestado' WHERE id = ?";

        Connection con = null;
        try {
            con = ConexionBD.obtenerConexion();
            con.setAutoCommit(false);

            try (PreparedStatement psCheck = con.prepareStatement(sqlEstadoEquipo)) {
                psCheck.setInt(1, prestamo.getEquipoId());
                try (ResultSet rs = psCheck.executeQuery()) {
                    if (!rs.next()) {
                        throw new IllegalArgumentException("El equipo seleccionado no existe.");
                    }
                    String estadoActual = rs.getString("estado");
                    if (!"Disponible".equalsIgnoreCase(estadoActual)) {
                        throw new IllegalStateException("El equipo no está disponible (estado actual: " + estadoActual + ").");
                    }
                }
            }

            try (PreparedStatement psInsert = con.prepareStatement(sqlInsert)) {
                psInsert.setInt(1, prestamo.getEquipoId());
                psInsert.setInt(2, prestamo.getEmpleadoId());
                psInsert.setDate(3, prestamo.getFechaDevolucionPrevista());
                psInsert.setString(4, prestamo.getObservaciones());
                psInsert.executeUpdate();
            }

            try (PreparedStatement psUpd = con.prepareStatement(sqlUpdateEquipo)) {
                psUpd.setInt(1, prestamo.getEquipoId());
                psUpd.executeUpdate();
            }

            con.commit();
        } catch (Exception e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    // ignorar error de rollback secundario
                }
            }
            throw new RuntimeException("Error al registrar préstamo: " + e.getMessage(), e);
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException ex) {
                    // ignorar error de cierre
                }
            }
        }
    }

    public void registrarDevolucion(int prestamoId, String estadoDevolucion, String observaciones) {
        String sqlBuscar = "SELECT equipo_id, estado_devolucion FROM prestamo WHERE id = ?";
        String sqlUpdatePrestamo = "UPDATE prestamo SET fecha_devolucion_real = CURRENT_TIMESTAMP, "
                + "estado_devolucion = ?, observaciones = COALESCE(?, observaciones) WHERE id = ?";
        String sqlUpdateEquipo = "UPDATE equipo SET estado = ? WHERE id = ?";

        String nuevoEstadoEquipo = "Devuelto - Con Daños".equals(estadoDevolucion)
                ? "En mantenimiento"
                : "Disponible";

        Connection con = null;
        try {
            con = ConexionBD.obtenerConexion();
            con.setAutoCommit(false);

            int equipoId;
            try (PreparedStatement psBus = con.prepareStatement(sqlBuscar)) {
                psBus.setInt(1, prestamoId);
                try (ResultSet rs = psBus.executeQuery()) {
                    if (!rs.next()) {
                        throw new IllegalArgumentException("El préstamo no existe.");
                    }
                    equipoId = rs.getInt("equipo_id");
                }
            }

            try (PreparedStatement psPrest = con.prepareStatement(sqlUpdatePrestamo)) {
                psPrest.setString(1, estadoDevolucion);
                psPrest.setString(2, observaciones);
                psPrest.setInt(3, prestamoId);
                psPrest.executeUpdate();
            }

            try (PreparedStatement psEq = con.prepareStatement(sqlUpdateEquipo)) {
                psEq.setString(1, nuevoEstadoEquipo);
                psEq.setInt(2, equipoId);
                psEq.executeUpdate();
            }

            con.commit();
        } catch (Exception e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    // ignorar
                }
            }
            throw new RuntimeException("Error al registrar devolución: " + e.getMessage(), e);
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException ex) {
                    // ignorar
                }
            }
        }
    }

    public void eliminarPrestamo(int id) {
        String sql = "DELETE FROM prestamo WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar préstamo: " + e.getMessage(), e);
        }
    }
}
