package com.techloan.service;

import com.techloan.model.dao.EmpleadoDAO;
import com.techloan.model.dao.EquipoDAO;
import com.techloan.model.dao.PrestamoDAO;
import com.techloan.model.dto.EmpleadoDTO;
import com.techloan.model.dto.EquipoDTO;
import com.techloan.model.dto.PrestamoDTO;
import java.util.List;

public class TechLoanFacade {

    private final EquipoDAO equipoDAO;
    private final EmpleadoDAO empleadoDAO;
    private final PrestamoDAO prestamoDAO;

    public TechLoanFacade() {
        this.equipoDAO = new EquipoDAO();
        this.empleadoDAO = new EmpleadoDAO();
        this.prestamoDAO = new PrestamoDAO();
    }

    // --- Equipos ---
    public List<EquipoDTO> obtenerTodosLosEquipos() {
        return equipoDAO.listarEquipos();
    }

    public void registrarEquipo(EquipoDTO equipo) {
        equipoDAO.registrarEquipo(equipo);
    }

    public EquipoDTO obtenerEquipoPorId(int id) {
        return equipoDAO.obtenerPorId(id);
    }

    public void actualizarEquipo(EquipoDTO equipo) {
        equipoDAO.actualizarEquipo(equipo);
    }

    public void eliminarEquipo(int id) {
        equipoDAO.eliminarEquipo(id);
    }

    // --- Empleados ---
    public List<EmpleadoDTO> obtenerTodosLosEmpleados() {
        return empleadoDAO.listarEmpleados();
    }

    public EmpleadoDTO obtenerEmpleadoPorId(int id) {
        return empleadoDAO.obtenerPorId(id);
    }

    public void registrarEmpleado(EmpleadoDTO empleado) {
        empleadoDAO.registrarEmpleado(empleado);
    }

    public void actualizarEmpleado(EmpleadoDTO empleado) {
        empleadoDAO.actualizarEmpleado(empleado);
    }

    public void eliminarEmpleado(int id) {
        empleadoDAO.eliminarEmpleado(id);
    }

    // --- Préstamos ---
    public List<PrestamoDTO> obtenerTodosLosPrestamos() {
        return prestamoDAO.listarPrestamos();
    }

    public PrestamoDTO obtenerPrestamoPorId(int id) {
        return prestamoDAO.obtenerPorId(id);
    }

    public void registrarPrestamo(PrestamoDTO prestamo) {
        prestamoDAO.registrarPrestamo(prestamo);
    }

    public void registrarDevolucion(int prestamoId, String estadoDevolucion, String observaciones) {
        prestamoDAO.registrarDevolucion(prestamoId, estadoDevolucion, observaciones);
    }

    public void eliminarPrestamo(int id) {
        prestamoDAO.eliminarPrestamo(id);
    }
}