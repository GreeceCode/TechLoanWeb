<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.techloan.model.dto.PrestamoDTO"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrar Devolución — TechLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%=request.getContextPath()%>/assets/theme.css" rel="stylesheet">
</head>
<body>
<%
    PrestamoDTO p = (PrestamoDTO) request.getAttribute("prestamo");
%>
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
            <h1 class="page-title">Registrar Devolución</h1>
            <p class="page-subtitle">
                Préstamo <span class="tabular-num fw-medium">#<%= p.getId() %></span> ·
                <strong><%= p.getCodigoEquipo() %></strong> (<%= p.getDescripcionEquipo() %>) ·
                <strong><%= p.getNombreEmpleado() %></strong>
            </p>
        </div>

        <form action="<%=request.getContextPath()%>/prestamos" method="post">
            <input type="hidden" name="accion" value="devolver">
            <input type="hidden" name="id" value="<%= p.getId() %>">

            <div class="mb-3">
                <label class="form-label">Estado de Devolución</label>
                <select name="estadoDevolucion" class="form-select" required>
                    <option value="Devuelto - Operativo">Devuelto - Operativo (vuelve a Disponible)</option>
                    <option value="Devuelto - Con Daños">Devuelto - Con Daños (pasa a En mantenimiento)</option>
                </select>
            </div>

            <div class="mb-4">
                <label class="form-label">Observaciones</label>
                <textarea name="observaciones" class="form-control" rows="3"><%= p.getObservaciones() != null ? p.getObservaciones() : "" %></textarea>
            </div>

            <div class="d-flex gap-2">
                <button type="submit" class="btn-dark-modern">Confirmar Devolución</button>
                <a href="<%=request.getContextPath()%>/prestamos" class="btn-soft-modern">Cancelar</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>