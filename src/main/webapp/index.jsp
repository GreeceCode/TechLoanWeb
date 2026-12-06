<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TechLoan — Gestión de Equipos y Préstamos</title>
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
            <a href="<%=request.getContextPath()%>/prestamos" class="nav-link-clean">Préstamos</a>
        </div>
    </div>
</nav>

<main class="container pb-5">
    <div class="hero-bg">
        <div class="surface-card p-4 p-md-5 mx-auto" style="max-width: 880px;">
            <div class="mb-4">
                <span class="status-pill status-neutral mb-2">Sistema de Control Interno</span>
                <h1 class="page-title" style="font-size: 1.85rem;">Préstamo de Equipos Tecnológicos</h1>
                <p class="page-subtitle">Administra el inventario de equipos, el registro de empleados y el historial de préstamos y devoluciones.</p>
            </div>

            <div class="row g-3 mt-2">
                <div class="col-md-4">
                    <a href="<%=request.getContextPath()%>/equipos" class="module-tile">
                        <div class="fw-semibold fs-6 mb-1">Equipos</div>
                        <div class="text-secondary small">Consulta, registra, edita y controla el estado de laptops, proyectores y tablets.</div>
                    </a>
                </div>
                <div class="col-md-4">
                    <a href="<%=request.getContextPath()%>/empleados" class="module-tile">
                        <div class="fw-semibold fs-6 mb-1">Empleados</div>
                        <div class="text-secondary small">Gestiona el padrón de colaboradores habilitados para solicitar equipos.</div>
                    </a>
                </div>
                <div class="col-md-4">
                    <a href="<%=request.getContextPath()%>/prestamos" class="module-tile">
                        <div class="fw-semibold fs-6 mb-1">Préstamos</div>
                        <div class="text-secondary small">Registra entregas, fechas previstas y devoluciones operativas o con daños.</div>
                    </a>
                </div>
            </div>

            <div class="d-flex flex-wrap gap-2 mt-4 pt-3 border-top">
                <a href="<%=request.getContextPath()%>/registrarEquipo.jsp" class="btn-dark-modern">+ Nuevo Equipo</a>
                <a href="<%=request.getContextPath()%>/empleados?accion=nuevo" class="btn-soft-modern">+ Nuevo Empleado</a>
                <a href="<%=request.getContextPath()%>/prestamos?accion=nuevo" class="btn-soft-modern">+ Registrar Préstamo</a>
            </div>
        </div>
    </div>
</main>
</body>
</html>