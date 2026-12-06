<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, com.techloan.model.dto.EquipoDTO, com.techloan.model.dto.EmpleadoDTO"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrar Préstamo — TechLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%=request.getContextPath()%>/assets/theme.css" rel="stylesheet">
</head>
<body>
<nav class="top-nav mb-4">
    <div class="container d-flex justify-content-between align-items-center">
        <a href="<%=request.getContextPath()%>/index.jsp" class="brand-mark">
            <span class="brand-dot"></span>
            <span>TechLoan</span>
        </a>
        <div class="d-flex gap-2">
            <a href="<%=request.getContextPath()%>/equipos" class="nav-link-clean">Equipos</a>
            <a href="<%=request.getContextPath()%>/empleados" class="nav-link-clean">Empleados</a>
            <a href="<%=request.getContextPath()%>/prestamos" class="nav-link-clean active">Préstamos</a>
        </div>
    </div>
</nav>

<main class="container pb-5">
    <div class="surface-card p-4 p-md-5 mx-auto" style="max-width: 640px;">
        <div class="mb-4">
            <h1 class="page-title">Registrar Nuevo Préstamo</h1>
            <p class="page-subtitle">Asigna un equipo disponible a un empleado</p>
        </div>

        <form action="<%=request.getContextPath()%>/prestamos" method="post">
            <input type="hidden" name="accion" value="registrar">

            <div class="mb-3">
                <label class="form-label">Equipo Disponible</label>
                <select name="equipoId" class="form-select" required>
                    <option value="">-- Selecciona un equipo --</option>
                    <%
                        List<EquipoDTO> equipos = (List<EquipoDTO>) request.getAttribute("equipos");
                        if (equipos != null) {
                            for (EquipoDTO eq : equipos) {
                                if ("Disponible".equals(eq.getEstado())) {
                    %>
                        <option value="<%= eq.getId() %>">
                            <%= eq.getCodigoInterno() %> — <%= eq.getMarca() %> <%= eq.getModelo() %> (<%= eq.getNumeroSerie() %>)
                        </option>
                    <%
                                }
                            }
                        }
                    %>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">Empleado</label>
                <select name="empleadoId" class="form-select" required>
                    <option value="">-- Selecciona un empleado --</option>
                    <%
                        List<EmpleadoDTO> empleados = (List<EmpleadoDTO>) request.getAttribute("empleados");
                        if (empleados != null) {
                            for (EmpleadoDTO emp : empleados) {
                    %>
                        <option value="<%= emp.getId() %>">
                            <%= emp.getDni() %> — <%= emp.getNombres() %> <%= emp.getApellidos() %>
                        </option>
                    <%
                            }
                        }
                    %>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">Fecha de Devolución Prevista</label>
                <input type="date" name="fechaDevolucionPrevista" class="form-control tabular-num" required>
            </div>

            <div class="mb-4">
                <label class="form-label">Observaciones</label>
                <textarea name="observaciones" class="form-control" rows="3" placeholder="Opcional: cargador, maletín, accesorios..."></textarea>
            </div>

            <div class="d-flex gap-2">
                <button type="submit" class="btn-dark-modern">Registrar Préstamo</button>
                <a href="<%=request.getContextPath()%>/prestamos" class="btn-soft-modern">Cancelar</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>