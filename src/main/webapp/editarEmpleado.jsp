<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.techloan.model.dto.EmpleadoDTO"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Editar Empleado — TechLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%=request.getContextPath()%>/assets/theme.css" rel="stylesheet">
</head>
<body>
<%
    EmpleadoDTO emp = (EmpleadoDTO) request.getAttribute("empleado");
%>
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
    <div class="surface-card p-4 p-md-5 mx-auto" style="max-width: 640px;">
        <div class="mb-4">
            <h1 class="page-title">Editar Empleado</h1>
            <p class="page-subtitle">Actualiza la información del colaborador #<%= emp.getId() %></p>
        </div>

        <form action="<%=request.getContextPath()%>/empleados" method="post">
            <input type="hidden" name="accion" value="actualizar">
            <input type="hidden" name="id" value="<%= emp.getId() %>">

            <div class="mb-3">
                <label class="form-label">DNI (8 dígitos)</label>
                <input type="text" name="dni" class="form-control tabular-num" maxlength="8" pattern="\d{8}" value="<%= emp.getDni() %>" required>
            </div>
            <div class="row g-3 mb-3">
                <div class="col-md-6">
                    <label class="form-label">Nombres</label>
                    <input type="text" name="nombres" class="form-control" maxlength="80" value="<%= emp.getNombres() %>" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Apellidos</label>
                    <input type="text" name="apellidos" class="form-control" maxlength="80" value="<%= emp.getApellidos() %>" required>
                </div>
            </div>
            <div class="mb-3">
                <label class="form-label">Correo electrónico</label>
                <input type="email" name="correo" class="form-control" maxlength="100" value="<%= emp.getCorreo() %>" required>
            </div>
            <div class="mb-4">
                <label class="form-label">Teléfono</label>
                <input type="text" name="telefono" class="form-control tabular-num" maxlength="15" value="<%= emp.getTelefono() != null ? emp.getTelefono() : "" %>">
            </div>

            <div class="d-flex gap-2">
                <button type="submit" class="btn-dark-modern">Guardar Cambios</button>
                <a href="<%=request.getContextPath()%>/empleados" class="btn-soft-modern">Cancelar</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>