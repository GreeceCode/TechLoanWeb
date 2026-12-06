package com.techloan.techloanweb.resources;

import com.techloan.model.dto.PrestamoDTO;
import com.techloan.service.TechLoanFacade;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Map;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PrestamoResource {

    private final TechLoanFacade facade = new TechLoanFacade();

    @GET
    public Response listarPrestamos() {
        List<PrestamoDTO> lista = facade.obtenerTodosLosPrestamos();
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
        PrestamoDTO prestamo = facade.obtenerPrestamoPorId(id);
        if (prestamo == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Préstamo no encontrado"))
                    .build();
        }
        return Response.ok(prestamo).build();
    }

    @POST
    public Response registrarPrestamo(PrestamoDTO dto) {
        if (dto == null || dto.getEquipoId() <= 0 || dto.getEmpleadoId() <= 0
                || dto.getFechaDevolucionPrevista() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "Debe enviar equipoId, empleadoId y fechaDevolucionPrevista (YYYY-MM-DD)"))
                    .build();
        }
        try {
            facade.registrarPrestamo(dto);
            return Response.status(Response.Status.CREATED).entity(dto).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", e.getMessage()))
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarPrestamo(@PathParam("id") int id) {
        if (id <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "El ID debe ser mayor que 0"))
                    .build();
        }
        PrestamoDTO existente = facade.obtenerPrestamoPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Préstamo no encontrado"))
                    .build();
        }
        try {
            facade.eliminarPrestamo(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(Map.of("error", "No se pudo eliminar el préstamo"))
                    .build();
        }
    }
}

