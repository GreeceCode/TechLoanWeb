<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Equipos — TechLoan</title>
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
            <a href="<%=request.getContextPath()%>/equipos" class="nav-link-clean active">Equipos</a>
            <a href="<%=request.getContextPath()%>/empleados" class="nav-link-clean">Empleados</a>
            <a href="<%=request.getContextPath()%>/prestamos" class="nav-link-clean">Préstamos</a>
        </div>
    </div>
</nav>

<main class="container pb-5">
    <div class="surface-card p-4">
        <div class="page-header-row">
            <div>
                <h1 class="page-title">Gestión de Equipos Tecnológicos</h1>
                <p class="page-subtitle">Inventario de hardware, códigos internos y disponibilidad</p>
            </div>
            <div class="d-flex gap-2">
                <a href="<%=request.getContextPath()%>/registrarEquipo.jsp" class="btn-dark-modern">+ Registrar Equipo</a>
                <a href="<%=request.getContextPath()%>/index.jsp" class="btn-soft-modern">Inicio</a>
            </div>
        </div>

        <c:set var="totalEquipos" value="0" />
        <c:set var="totalDisponibles" value="0" />
        <c:set var="totalPrestados" value="0" />
        <c:set var="totalMantenimiento" value="0" />
        <c:forEach var="item" items="${equipos}">
            <c:set var="totalEquipos" value="${totalEquipos + 1}" />
            <c:if test="${item.estado == 'Disponible'}">
                <c:set var="totalDisponibles" value="${totalDisponibles + 1}" />
            </c:if>
            <c:if test="${item.estado == 'Prestado'}">
                <c:set var="totalPrestados" value="${totalPrestados + 1}" />
            </c:if>
            <c:if test="${item.estado == 'En mantenimiento'}">
                <c:set var="totalMantenimiento" value="${totalMantenimiento + 1}" />
            </c:if>
        </c:forEach>

        <div class="kpi-strip">
            <div class="kpi-chip">
                <span class="text-secondary">Total:</span>
                <strong>${totalEquipos}</strong>
            </div>
            <div class="kpi-chip">
                <span class="status-pill status-available py-0 px-2">Disponible</span>
                <strong>${totalDisponibles}</strong>
            </div>
            <div class="kpi-chip">
                <span class="status-pill status-loaned py-0 px-2">Prestado</span>
                <strong>${totalPrestados}</strong>
            </div>
            <div class="kpi-chip">
                <span class="status-pill status-maintenance py-0 px-2">En mantenimiento</span>
                <strong>${totalMantenimiento}</strong>
            </div>
        </div>

        <div class="search-box-wrap">
            <input type="text" id="filtroEquipos" class="form-control" placeholder="Buscar por código, marca, serie o estado...">
        </div>

        <div class="table-responsive">
            <table class="table table-modern" id="tablaEquipos">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Código Interno</th>
                        <th>Marca y Modelo</th>
                        <th>Nº Serie</th>
                        <th>Estado</th>
                        <th class="text-end">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="e" items="${equipos}">
                        <c:set var="pillClass" value="status-neutral" />
                        <c:if test="${e.estado == 'Disponible'}">
                            <c:set var="pillClass" value="status-available" />
                        </c:if>
                        <c:if test="${e.estado == 'Prestado'}">
                            <c:set var="pillClass" value="status-loaned" />
                        </c:if>
                        <c:if test="${e.estado == 'En mantenimiento'}">
                            <c:set var="pillClass" value="status-maintenance" />
                        </c:if>
                        <tr>
                            <td class="tabular-num text-secondary">#${e.id}</td>
                            <td class="tabular-num fw-medium">${e.codigoInterno}</td>
                            <td>
                                <div class="fw-medium">${e.marca}</div>
                                <div class="text-secondary small">${e.modelo}</div>
                            </td>
                            <td class="tabular-num text-secondary">${e.numeroSerie}</td>
                            <td><span class="status-pill ${pillClass}">${e.estado}</span></td>
                            <td class="text-end text-nowrap">
                                <a href="<%=request.getContextPath()%>/equipos?accion=editar&id=${e.id}"
                                   class="btn btn-sm btn-outline-dark rounded-3 me-1">Editar</a>
                                <a href="<%=request.getContextPath()%>/equipos?accion=eliminar&id=${e.id}"
                                   class="btn btn-sm btn-outline-danger rounded-3"
                                   onclick="return confirm('¿Estás seguro de eliminar este equipo?');">Eliminar</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</main>

<script>
    document.getElementById("filtroEquipos").addEventListener("input", function () {
        const query = this.value.toLowerCase().trim();
        const rows = document.querySelectorAll("#tablaEquipos tbody tr");
        rows.forEach(row => {
            const text = row.textContent.toLowerCase();
            row.style.display = text.includes(query) ? "" : "none";
        });
    });
</script>
</body>
</html>