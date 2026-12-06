package com.techloan.controller;

import com.techloan.model.dto.EmpleadoDTO;
import com.techloan.model.dto.EquipoDTO;
import com.techloan.model.dto.PrestamoDTO;
import com.techloan.service.TechLoanFacade;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet(name = "PrestamoServlet", urlPatterns = {"/prestamos"})
public class PrestamoServlet extends HttpServlet {

    private final TechLoanFacade facade = new TechLoanFacade();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null || accion.isBlank()) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo": {
                List<EquipoDTO> equipos = facade.obtenerTodosLosEquipos();
                List<EmpleadoDTO> empleados = facade.obtenerTodosLosEmpleados();
                request.setAttribute("equipos", equipos);
                request.setAttribute("empleados", empleados);
                request.getRequestDispatcher("/registrarPrestamo.jsp").forward(request, response);
                break;
            }
            case "devolver": {
                int id = Integer.parseInt(request.getParameter("id"));
                PrestamoDTO prestamo = facade.obtenerPrestamoPorId(id);
                request.setAttribute("prestamo", prestamo);
                request.getRequestDispatcher("/devolverPrestamo.jsp").forward(request, response);
                break;
            }
            case "eliminar": {
                int id = Integer.parseInt(request.getParameter("id"));
                facade.eliminarPrestamo(id);
                response.sendRedirect(request.getContextPath() + "/prestamos");
                break;
            }
            case "listar":
            default: {
                List<PrestamoDTO> lista = facade.obtenerTodosLosPrestamos();
                request.setAttribute("prestamos", lista);
                request.getRequestDispatcher("/listarPrestamos.jsp").forward(request, response);
                break;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        try {
            if ("devolver".equals(accion)) {
                int prestamoId = Integer.parseInt(request.getParameter("id"));
                String estadoDevolucion = request.getParameter("estadoDevolucion");
                String observaciones = request.getParameter("observaciones");
                facade.registrarDevolucion(prestamoId, estadoDevolucion, observaciones);
            } else {
                PrestamoDTO p = new PrestamoDTO();
                p.setEquipoId(Integer.parseInt(request.getParameter("equipoId")));
                p.setEmpleadoId(Integer.parseInt(request.getParameter("empleadoId")));
                p.setFechaDevolucionPrevista(Date.valueOf(request.getParameter("fechaDevolucionPrevista")));
                p.setObservaciones(request.getParameter("observaciones"));
                facade.registrarPrestamo(p);
            }
            response.sendRedirect(request.getContextPath() + "/prestamos");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("prestamos", facade.obtenerTodosLosPrestamos());
            request.getRequestDispatcher("/listarPrestamos.jsp").forward(request, response);
        }
    }
}