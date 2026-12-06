<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, com.techloan.model.dto.EmpleadoDTO"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Empleados — TechLoan</title>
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
            <a href="<%=request.getContextPath()%>/empleados" class="nav-link-clean active">Empleados</a>
            <a href="<%=request.getContextPath()%>/prestamos" class="nav-link-clean">Préstamos</a>
        </div>
    </div>
</nav>

<main class="container pb-5">
    <div class="surface-card p-4">
        <div class="page-header-row">
            <div>
                <h1 class="page-title">Gestión de Empleados</h1>
                <p class="page-subtitle">Directorio de colaboradores registrados en el sistema</p>
            </div>
            <div class="d-flex gap-2">
                <a href="<%=request.getContextPath()%>/empleados?accion=nuevo" class="btn-dark-modern">+ Registrar Empleado</a>
                <a href="<%=request.getContextPath()%>/index.jsp" class="btn-soft-modern">Inicio</a>
            </div>
        </div>

        <%
            List<EmpleadoDTO> empleados = (List<EmpleadoDTO>) request.getAttribute("empleados");
            int totalEmpleados = (empleados != null) ? empleados.size() : 0;
        %>

        <div class="kpi-strip">
            <div class="kpi-chip">
                <span class="text-secondary">Total registrados:</span>
                <strong><%= totalEmpleados %></strong>
            </div>
        </div>

        <div class="search-box-wrap">
            <input type="text" id="filtroEmpleados" class="form-control" placeholder="Buscar por DNI, nombre o correo...">
        </div>

        <div class="table-responsive">
            <table class="table table-modern" id="tablaEmpleados">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>DNI</th>
                        <th>Nombres y Apellidos</th>
                        <th>Correo</th>
                        <th>Teléfono</th>
                        <th class="text-end">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    if (empleados != null && !empleados.isEmpty()) {
                        for (EmpleadoDTO e : empleados) {
                %>
                    <tr>
                        <td class="tabular-num text-secondary">#<%= e.getId() %></td>
                        <td class="tabular-num fw-medium"><%= e.getDni() %></td>
                        <td class="fw-medium"><%= e.getNombres() %> <%= e.getApellidos() %></td>
                        <td class="text-secondary"><%= e.getCorreo() %></td>
                        <td class="tabular-num text-secondary"><%= e.getTelefono() != null && !e.getTelefono().isBlank() ? e.getTelefono() : "—" %></td>
                        <td class="text-end text-nowrap">
                            <a href="<%=request.getContextPath()%>/empleados?accion=editar&id=<%= e.getId() %>" class="btn btn-sm btn-outline-dark rounded-3 me-1">Editar</a>
                            <a href="<%=request.getContextPath()%>/empleados?accion=eliminar&id=<%= e.getId() %>"
                               class="btn btn-sm btn-outline-danger rounded-3"
                               onclick="return confirm('¿Eliminar este empleado?');">Eliminar</a>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="6" class="text-center text-secondary py-4">No hay empleados registrados todavía.</td>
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
    document.getElementById("filtroEmpleados").addEventListener("input", function () {
        const query = this.value.toLowerCase().trim();
        const rows = document.querySelectorAll("#tablaEmpleados tbody tr");
        rows.forEach(row => {
            const text = row.textContent.toLowerCase();
            row.style.display = text.includes(query) ? "" : "none";
        });
    });
</script>
</body>
</html>