package com.techloan.techloanweb.resources;

import com.techloan.model.dto.EmpleadoDTO;
import com.techloan.service.TechLoanFacade;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Map;

@Path("/empleados")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmpleadoResource {

    private final TechLoanFacade facade = new TechLoanFacade();

    @GET
    public Response listarEmpleados() {
        List<EmpleadoDTO> lista = facade.obtenerTodosLosEmpleados();
        return Response.ok(lista).build();
    }

    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") int id) {
        if (id <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "El ID debe ser mayor que 0"))
                    .build();
        }
        EmpleadoDTO emp = facade.obtenerEmpleadoPorId(id);
        if (emp == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Empleado no encontrado"))
                    .build();
        }
        return Response.ok(emp).build();
    }

    @POST
    public Response crearEmpleado(EmpleadoDTO dto) {
        String error = validarEmpleado(dto);
        if (error != null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", error))
                    .build();
        }
        try {
            facade.registrarEmpleado(dto);
            return Response.status(Response.Status.CREATED).entity(dto).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "No se pudo registrar el empleado: verifique DNI o correo duplicado"))
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response actualizarEmpleado(@PathParam("id") int id, EmpleadoDTO dto) {
        if (id <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "El ID debe ser mayor que 0"))
                    .build();
        }
        String error = validarEmpleado(dto);
        if (error != null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", error))
                    .build();
        }
        EmpleadoDTO existente = facade.obtenerEmpleadoPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Empleado no encontrado"))
                    .build();
        }
        try {
            dto.setId(id);
            facade.actualizarEmpleado(dto);
            return Response.ok(dto).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "No se pudo actualizar el empleado"))
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarEmpleado(@PathParam("id") int id) {
        if (id <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "El ID debe ser mayor que 0"))
                    .build();
        }
        EmpleadoDTO existente = facade.obtenerEmpleadoPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Empleado no encontrado"))
                    .build();
        }
        try {
            facade.eliminarEmpleado(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(Map.of("error", "No se puede eliminar el empleado porque tiene préstamos asociados"))
                    .build();
        }
    }

    private String validarEmpleado(EmpleadoDTO dto) {
        if (dto == null) {
            return "El cuerpo de la petición no puede estar vacío";
        }
        if (esVacio(dto.getDni()) || !dto.getDni().trim().matches("\\d{8}")) {
            return "El campo dni debe tener exactamente 8 dígitos";
        }
        if (esVacio(dto.getNombres())) {
            return "El campo nombres es obligatorio";
        }
        if (esVacio(dto.getApellidos())) {
            return "El campo apellidos es obligatorio";
        }
        if (esVacio(dto.getCorreo())) {
            return "El campo correo es obligatorio";
        }
        return null;
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}