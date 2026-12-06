package com.techloan.model.dao;

import com.techloan.conexion.ConexionBD;
import com.techloan.model.dto.EmpleadoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    public List<EmpleadoDTO> listarEmpleados() {
        List<EmpleadoDTO> lista = new ArrayList<>();
        String sql = "SELECT id, dni, nombres, apellidos, correo, telefono FROM empleado ORDER BY id DESC";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                EmpleadoDTO emp = new EmpleadoDTO();
                emp.setId(rs.getInt("id"));
                emp.setDni(rs.getString("dni"));
                emp.setNombres(rs.getString("nombres"));
                emp.setApellidos(rs.getString("apellidos"));
                emp.setCorreo(rs.getString("correo"));
                emp.setTelefono(rs.getString("telefono"));
                lista.add(emp);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar empleados: " + e.getMessage(), e);
        }
        return lista;
    }

    public EmpleadoDTO obtenerPorId(int id) {
        String sql = "SELECT id, dni, nombres, apellidos, correo, telefono FROM empleado WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    EmpleadoDTO emp = new EmpleadoDTO();
                    emp.setId(rs.getInt("id"));
                    emp.setDni(rs.getString("dni"));
                    emp.setNombres(rs.getString("nombres"));
                    emp.setApellidos(rs.getString("apellidos"));
                    emp.setCorreo(rs.getString("correo"));
                    emp.setTelefono(rs.getString("telefono"));
                    return emp;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener empleado por ID: " + e.getMessage(), e);
        }
        return null;
    }

    public void registrarEmpleado(EmpleadoDTO emp) {
        String sql = "INSERT INTO empleado (dni, nombres, apellidos, correo, telefono) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setString(4, emp.getCorreo());
            ps.setString(5, emp.getTelefono());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar empleado: " + e.getMessage(), e);
        }
    }

    public void actualizarEmpleado(EmpleadoDTO emp) {
        String sql = "UPDATE empleado SET dni = ?, nombres = ?, apellidos = ?, correo = ?, telefono = ? WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setString(4, emp.getCorreo());
            ps.setString(5, emp.getTelefono());
            ps.setInt(6, emp.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar empleado: " + e.getMessage(), e);
        }
    }

    public void eliminarEmpleado(int id) {
        String sql = "DELETE FROM empleado WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar empleado: " + e.getMessage(), e);
        }
    }
}
