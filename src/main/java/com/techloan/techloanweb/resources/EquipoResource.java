package com.techloan.techloanweb.resources;

import com.techloan.model.dto.EquipoDTO;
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

@Path("/equipos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EquipoResource {

    private final TechLoanFacade facade = new TechLoanFacade();

    @GET
    public Response listarEquipos() {
        List<EquipoDTO> lista = facade.obtenerTodosLosEquipos();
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
        EquipoDTO equipo = facade.obtenerEquipoPorId(id);
        if (equipo == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Equipo no encontrado"))
                    .build();
        }
        return Response.ok(equipo).build();
    }

    @POST
    public Response crearEquipo(EquipoDTO dto) {
        String errorValidacion = validarEquipo(dto);
        if (errorValidacion != null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", errorValidacion))
                    .build();
        }
        try {
            facade.registrarEquipo(dto);
            return Response.status(Response.Status.CREATED).entity(dto).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "No se pudo registrar el equipo: verifique datos duplicados o tipoId válido"))
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response actualizarEquipo(@PathParam("id") int id, EquipoDTO dto) {
        if (id <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "El ID debe ser mayor que 0"))
                    .build();
        }
        String errorValidacion = validarEquipo(dto);
        if (errorValidacion != null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", errorValidacion))
                    .build();
        }
        EquipoDTO existente = facade.obtenerEquipoPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Equipo no encontrado"))
                    .build();
        }
        try {
            dto.setId(id);
            facade.actualizarEquipo(dto);
            return Response.ok(dto).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "No se pudo actualizar el equipo"))
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarEquipo(@PathParam("id") int id) {
        if (id <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "El ID debe ser mayor que 0"))
                    .build();
        }
        EquipoDTO existente = facade.obtenerEquipoPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Equipo no encontrado"))
                    .build();
        }
        try {
            facade.eliminarEquipo(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(Map.of("error", "No se puede eliminar el equipo porque tiene registros asociados"))
                    .build();
        }
    }

    private String validarEquipo(EquipoDTO dto) {
        if (dto == null) {
            return "El cuerpo de la petición no puede estar vacío";
        }
        if (esVacio(dto.getCodigoInterno())) {
            return "El campo codigoInterno es obligatorio";
        }
        if (dto.getTipoId() <= 0) {
            return "El campo tipoId debe ser un ID válido mayor que 0";
        }
        if (esVacio(dto.getMarca())) {
            return "El campo marca es obligatorio";
        }
        if (esVacio(dto.getModelo())) {
            return "El campo modelo es obligatorio";
        }
        if (esVacio(dto.getNumeroSerie())) {
            return "El campo numeroSerie es obligatorio";
        }
        if (esVacio(dto.getEstado())) {
            return "El campo estado es obligatorio";
        }
        return null;
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}