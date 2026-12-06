<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, com.techloan.model.dto.PrestamoDTO"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Préstamos — TechLoan</title>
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
    <div class="surface-card p-4">
        <div class="page-header-row">
            <div>
                <h1 class="page-title">Gestión de Préstamos</h1>
                <p class="page-subtitle">Control de entregas, devoluciones y estado de equipos</p>
            </div>
            <div class="d-flex gap-2">
                <a href="<%=request.getContextPath()%>/prestamos?accion=nuevo" class="btn-dark-modern">+ Registrar Préstamo</a>
                <a href="<%=request.getContextPath()%>/index.jsp" class="btn-soft-modern">Inicio</a>
            </div>
        </div>

        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="alert alert-danger rounded-3"><%= error %></div>
        <%
            }

            List<PrestamoDTO> prestamos = (List<PrestamoDTO>) request.getAttribute("prestamos");
            int totalPrestamos = 0;
            int totalActivos = 0;
            int totalOperativos = 0;
            int totalDanios = 0;

            if (prestamos != null) {
                totalPrestamos = prestamos.size();
                for (PrestamoDTO item : prestamos) {
                    String est = item.getEstadoDevolucion();
                    if ("Activo".equals(est)) {
                        totalActivos++;
                    } else if ("Devuelto - Operativo".equals(est)) {
                        totalOperativos++;
                    } else if ("Devuelto - Con Daños".equals(est)) {
                        totalDanios++;
                    }
                }
            }
        %>

        <div class="kpi-strip">
            <div class="kpi-chip">
                <span class="text-secondary">Total:</span>
                <strong><%= totalPrestamos %></strong>
            </div>
            <div class="kpi-chip">
                <span class="status-pill status-loaned py-0 px-2">Activo</span>
                <strong><%= totalActivos %></strong>
            </div>
            <div class="kpi-chip">
                <span class="status-pill status-available py-0 px-2">Devuelto - Operativo</span>
                <strong><%= totalOperativos %></strong>
            </div>
            <div class="kpi-chip">
                <span class="status-pill status-maintenance py-0 px-2">Devuelto - Con Daños</span>
                <strong><%= totalDanios %></strong>
            </div>
        </div>

        <div class="search-box-wrap">
            <input type="text" id="filtroPrestamos" class="form-control" placeholder="Buscar por equipo, empleado o estado...">
        </div>

        <div class="table-responsive">
            <table class="table table-modern" id="tablaPrestamos">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Equipo</th>
                        <th>Empleado</th>
                        <th>Préstamo</th>
                        <th>Prevista</th>
                        <th>Devolución</th>
                        <th>Estado</th>
                        <th>Observaciones</th>
                        <th class="text-end">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    if (prestamos != null && !prestamos.isEmpty()) {
                        for (PrestamoDTO p : prestamos) {
                            String estado = p.getEstadoDevolucion();
                            String pillClass = "status-neutral";
                            if ("Activo".equals(estado)) {
                                pillClass = "status-loaned";
                            } else if ("Devuelto - Operativo".equals(estado)) {
                                pillClass = "status-available";
                            } else if ("Devuelto - Con Daños".equals(estado)) {
                                pillClass = "status-maintenance";
                            }
                %>
                    <tr>
                        <td class="tabular-num text-secondary">#<%= p.getId() %></td>
                        <td>
                            <div class="fw-medium"><%= p.getCodigoEquipo() %></div>
                            <div class="text-secondary small"><%= p.getDescripcionEquipo() %></div>
                        </td>
                        <td class="fw-medium"><%= p.getNombreEmpleado() %></td>
                        <td class="tabular-num text-secondary small"><%= p.getFechaPrestamo() != null ? p.getFechaPrestamo() : "" %></td>
                        <td class="tabular-num"><%= p.getFechaDevolucionPrevista() %></td>
                        <td class="tabular-num text-secondary small"><%= p.getFechaDevolucionReal() != null ? p.getFechaDevolucionReal() : "—" %></td>
                        <td><span class="status-pill <%= pillClass %>"><%= estado %></span></td>
                        <td class="text-secondary small"><%= p.getObservaciones() != null && !p.getObservaciones().isBlank() ? p.getObservaciones() : "—" %></td>
                        <td class="text-end text-nowrap">
                            <% if ("Activo".equals(estado)) { %>
                                <a href="<%=request.getContextPath()%>/prestamos?accion=devolver&id=<%= p.getId() %>"
                                   class="btn btn-sm btn-outline-success rounded-3 me-1">Devolver</a>
                            <% } %>
                            <a href="<%=request.getContextPath()%>/prestamos?accion=eliminar&id=<%= p.getId() %>"
                               class="btn btn-sm btn-outline-danger rounded-3"
                               onclick="return confirm('¿Eliminar este registro de préstamo?');">Eliminar</a>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="9" class="text-center text-secondary py-4">No hay préstamos registrados todavía.</td>
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</main>

<script>
    document.getElementById("filtroPrestamos").addEventListener("input", function () {
        const query = this.value.toLowerCase().trim();
        const rows = document.querySelectorAll("#tablaPrestamos tbody tr");
        rows.forEach(row => {
            const text = row.textContent.toLowerCase();
            row.style.display = text.includes(query) ? "" : "none";
        });
    });
</script>
</body>
</html>