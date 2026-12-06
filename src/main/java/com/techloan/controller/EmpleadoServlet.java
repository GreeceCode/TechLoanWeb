package com.techloan.controller;

import com.techloan.model.dto.EmpleadoDTO;
import com.techloan.service.TechLoanFacade;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "EmpleadoServlet", urlPatterns = {"/empleados"})
public class EmpleadoServlet extends HttpServlet {

    private final TechLoanFacade facade = new TechLoanFacade();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null || accion.isBlank()) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo":
                request.getRequestDispatcher("/registrarEmpleado.jsp").forward(request, response);
                break;
            case "editar": {
                int id = Integer.parseInt(request.getParameter("id"));
                EmpleadoDTO empleado = facade.obtenerEmpleadoPorId(id);
                request.setAttribute("empleado", empleado);
                request.getRequestDispatcher("/editarEmpleado.jsp").forward(request, response);
                break;
            }
            case "eliminar": {
                int id = Integer.parseInt(request.getParameter("id"));
                facade.eliminarEmpleado(id);
                response.sendRedirect(request.getContextPath() + "/empleados");
                break;
            }
            case "listar":
            default: {
                List<EmpleadoDTO> lista = facade.obtenerTodosLosEmpleados();
                request.setAttribute("empleados", lista);
                request.getRequestDispatcher("/listarEmpleados.jsp").forward(request, response);
                break;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        EmpleadoDTO emp = new EmpleadoDTO();
        emp.setDni(request.getParameter("dni"));
        emp.setNombres(request.getParameter("nombres"));
        emp.setApellidos(request.getParameter("apellidos"));
        emp.setCorreo(request.getParameter("correo"));
        emp.setTelefono(request.getParameter("telefono"));

        if ("actualizar".equals(accion)) {
            emp.setId(Integer.parseInt(request.getParameter("id")));
            facade.actualizarEmpleado(emp);
        } else {
            facade.registrarEmpleado(emp);
        }

        response.sendRedirect(request.getContextPath() + "/empleados");
    }
}