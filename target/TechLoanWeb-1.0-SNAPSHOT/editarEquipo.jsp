<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Editar Equipo — TechLoan</title>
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
    <div class="surface-card p-4 p-md-5 mx-auto" style="max-width: 640px;">
        <div class="mb-4">
            <h1 class="page-title">Editar Equipo</h1>
            <p class="page-subtitle">Modifica los datos del equipo <span class="tabular-num fw-medium">#${equipo.id}</span></p>
        </div>

        <form action="<%=request.getContextPath()%>/equipos" method="POST">
            <input type="hidden" name="id" value="${equipo.id}">

            <div class="mb-3">
                <label class="form-label">Código Interno</label>
                <input type="text" class="form-control tabular-num" name="codigoInterno" value="${equipo.codigoInterno}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Tipo ID</label>
                <input type="number" class="form-control tabular-num" name="tipoId" value="${equipo.tipoId}" min="1" required>
            </div>
            <div class="row g-3 mb-3">
                <div class="col-md-6">
                    <label class="form-label">Marca</label>
                    <input type="text" class="form-control" name="marca" value="${equipo.marca}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Modelo</label>
                    <input type="text" class="form-control" name="modelo" value="${equipo.modelo}" required>
                </div>
            </div>
            <div class="mb-3">
                <label class="form-label">Nº de Serie</label>
                <input type="text" class="form-control tabular-num" name="numeroSerie" value="${equipo.numeroSerie}" required>
            </div>
            <div class="mb-4">
                <label class="form-label">Estado</label>
                <select class="form-select" name="estado">
                    <option value="Disponible" ${equipo.estado == 'Disponible' ? 'selected' : ''}>Disponible</option>
                    <option value="Prestado" ${equipo.estado == 'Prestado' ? 'selected' : ''}>Prestado</option>
                    <option value="En mantenimiento" ${equipo.estado == 'En mantenimiento' ? 'selected' : ''}>En mantenimiento</option>
                </select>
            </div>

            <div class="d-flex gap-2">
                <button type="submit" class="btn-dark-modern">Actualizar Equipo</button>
                <a href="<%=request.getContextPath()%>/equipos" class="btn-soft-modern">Cancelar</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>