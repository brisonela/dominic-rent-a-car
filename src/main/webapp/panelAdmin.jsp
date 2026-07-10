<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <jsp:include page="includes/head.jsp" />
</head>
<body>

<jsp:include page="includes/header.jsp" />

<section class="py-5 bg-light">
    <div class="container">
        <h1 class="fw-bold mb-4">Panel Administrador</h1>

        <ul class="nav nav-tabs mb-4" id="adminTabs" role="tablist">
            <li class="nav-item">
                <button class="nav-link active" data-bs-toggle="tab" data-bs-target="#usuarios">
                    Usuarios (${listaUsuarios.size()})
                </button>
            </li>
            <li class="nav-item">
                <button class="nav-link" data-bs-toggle="tab" data-bs-target="#vehiculos">
                    Vehículos (${listaVehiculos.size()})
                </button>
            </li>
            <li class="nav-item">
                <button class="nav-link" data-bs-toggle="tab" data-bs-target="#reservas">
                    Reservas (${listaReservas.size()})
                </button>
            </li>
        </ul>

        <div class="tab-content">

            <!-- USUARIOS -->
            <div class="tab-pane fade show active" id="usuarios">
                <div class="table-responsive">
                    <table class="table table-striped table-sm align-middle">
                        <thead class="table-dark">
                            <tr>
                                <th>#</th><th>Nombres</th><th>Apellidos</th>
                                <th>Correo</th><th>Teléfono</th><th>Rol</th><th>Estado</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="u" items="${listaUsuarios}">
                                <tr>
                                    <td>${u.idUsuario}</td>
                                    <td>${u.nombres}</td>
                                    <td>${u.apellidos}</td>
                                    <td>${u.correo}</td>
                                    <td>${not empty u.telefono ? u.telefono : '—'}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${u.idRol == 1}">Cliente</c:when>
                                            <c:when test="${u.idRol == 2}">Propietario</c:when>
                                            <c:when test="${u.idRol == 3}">Admin</c:when>
                                            <c:otherwise>${u.idRol}</c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <span class="badge ${u.estado == 'activo' ? 'bg-success' : 'bg-secondary'}">
                                            ${u.estado}
                                        </span>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- VEHÍCULOS -->
            <div class="tab-pane fade" id="vehiculos">
                <div class="table-responsive">
                    <table class="table table-striped table-sm align-middle">
                        <thead class="table-dark">
                            <tr>
                                <th>#</th><th>Nombre</th><th>Placa</th><th>Estado</th><th>Descripción</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="v" items="${listaVehiculos}">
                                <tr>
                                    <td>${v.idVehiculo}</td>
                                    <td>${v.nombre}</td>
                                    <td>${not empty v.placa ? v.placa : '—'}</td>
                                    <td>
                                        <span class="badge ${v.estado == 'Disponible' ? 'bg-success' : 'bg-secondary'}">
                                            ${v.estado}
                                        </span>
                                    </td>
                                    <td>${v.descripcion}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- RESERVAS -->
            <div class="tab-pane fade" id="reservas">
                <div class="table-responsive">
                    <table class="table table-striped table-sm align-middle">
                        <thead class="table-dark">
                            <tr>
                                <th>#</th><th>Cliente</th><th>Vehículo</th>
                                <th>Inicio</th><th>Fin</th><th>Estado</th><th>Registrada</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="r" items="${listaReservas}">
                                <tr>
                                    <td>${r.idReserva}</td>
                                    <td>${r.nombresUsuario} ${r.apellidosUsuario}</td>
                                    <td>${r.nombreVehiculo}</td>
                                    <td>${r.fechaInicio}</td>
                                    <td>${r.fechaFin}</td>
                                    <td>
                                        <span class="badge
                                            ${r.estadoReserva == 'Pendiente' ? 'bg-warning text-dark' :
                                              r.estadoReserva == 'Aceptada'  ? 'bg-success' :
                                              r.estadoReserva == 'Rechazada' ? 'bg-danger'  : 'bg-secondary'}">
                                            ${r.estadoReserva}
                                        </span>
                                    </td>
                                    <td>${r.fechaRegistro}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>

        </div>
    </div>
</section>

<jsp:include page="includes/footer.jsp" />
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
