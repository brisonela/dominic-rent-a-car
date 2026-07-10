<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <jsp:include page="includes/head.jsp" />
    </head>

    <body>

        <jsp:include page="includes/header.jsp" />

        <section class="py-5 bg-light">
            <div class="container">

                <div class="text-center mb-5">
                    <h1 class="fw-bold">Panel Propietario</h1>
                    <p class="lead">
                        Gestiona tus vehículos y las solicitudes de reserva.
                    </p>
                </div>

                <c:if test="${param.ok == 'actualizado'}">
                    <div class="alert alert-success alert-dismissible fade show">
                        El estado de la reserva fue actualizado correctamente.

                        <button
                            type="button"
                            class="btn-close"
                            data-bs-dismiss="alert"
                            aria-label="Cerrar">
                        </button>
                    </div>
                </c:if>

                <c:if test="${param.error == 'datos'}">
                    <div class="alert alert-danger">
                        No se recibieron todos los datos necesarios.
                    </div>
                </c:if>

                <c:if test="${param.error == 'id'}">
                    <div class="alert alert-danger">
                        El identificador de la reserva no es válido.
                    </div>
                </c:if>

                <c:if test="${param.error == 'actualizacion'}">
                    <div class="alert alert-danger">
                        No se pudo actualizar la reserva. Puede que ya haya sido procesada o no pertenezca a uno de tus vehículos.
                    </div>
                </c:if>

                <c:if test="${param.ok == 'vehiculoCreado'}">
                    <div class="alert alert-success">
                        El vehículo fue registrado correctamente.
                    </div>
                </c:if>

                <c:if test="${param.ok == 'vehiculoActualizado'}">
                    <div class="alert alert-success">
                        El vehículo fue actualizado correctamente.
                    </div>
                </c:if>

                <c:if test="${param.ok == 'vehiculoDesactivado'}">
                    <div class="alert alert-success">
                        El vehículo fue desactivado correctamente.
                    </div>
                </c:if>

                <c:if test="${param.error == 'idVehiculo'}">
                    <div class="alert alert-danger">
                        El identificador del vehículo no es válido.
                    </div>
                </c:if>

                <c:if test="${param.error == 'vehiculoNoEncontrado'}">
                    <div class="alert alert-danger">
                        El vehículo no existe o no pertenece al usuario autenticado.
                    </div>
                </c:if>

                <c:if test="${param.error == 'desactivarVehiculo'}">
                    <div class="alert alert-danger">
                        No se pudo desactivar el vehículo.
                    </div>
                </c:if>

                <div class="d-flex justify-content-between align-items-center mb-3">
                    <div>
                        <h2 class="h4 mb-1">Mis vehículos</h2>
                        <p class="text-muted mb-0">
                            Vehículos registrados bajo tu propiedad.
                        </p>
                    </div>

                    <a
                        href="${pageContext.request.contextPath}/vehiculoPropietario?accion=nuevo"
                        class="btn btn-primary">
                        Registrar vehículo
                    </a>
                </div>

                <c:choose>

                    <c:when test="${empty listaVehiculos}">
                        <div class="alert alert-info">
                            No tienes vehículos registrados.
                        </div>
                    </c:when>

                    <c:otherwise>
                        <div class="table-responsive mb-5">

                            <table class="table table-striped table-hover align-middle">
                                <thead class="table-dark">
                                    <tr>
                                        <th>ID</th>
                                        <th>Vehículo</th>
                                        <th>Marca y modelo</th>
                                        <th>Año</th>
                                        <th>Placa</th>
                                        <th>Precio por día</th>
                                        <th>Estado</th>
                                        <th>Acciones</th>
                                    </tr>
                                </thead>

                                <tbody>
                                    <c:forEach var="v" items="${listaVehiculos}">
                                        <tr>
                                            <td>
                                                <c:out value="${v.idVehiculo}" />
                                            </td>

                                            <td>
                                                <div class="d-flex align-items-center">
                                                    <c:if test="${not empty v.imagen}">
                                                        <img
                                                            src="<c:out value='${v.imagen}' />"
                                                            alt="<c:out value='${v.nombre}' />"
                                                            width="80"
                                                            height="50"
                                                            class="rounded me-3"
                                                            style="object-fit: cover;"
                                                            >
                                                    </c:if>

                                                    <span>
                                                        <c:out value="${v.nombre}" />
                                                    </span>
                                                </div>
                                            </td>

                                            <td>
                                                <c:out value="${v.marca}" />
                                                <c:out value="${v.modelo}" />
                                            </td>

                                            <td>
                                                <c:out value="${v.anio}" />
                                            </td>

                                            <td>
                                                <c:out value="${v.placa}" />
                                            </td>

                                            <td>
                                                S/
                                                <fmt:formatNumber
                                                    value="${v.precioDia}"
                                                    minFractionDigits="2"
                                                    maxFractionDigits="2"
                                                    />
                                            </td>

                                            <td>
                                                <span class="badge
                                                      ${v.estado == 'Disponible' ? 'bg-success' :
                                                        v.estado == 'Mantenimiento' ? 'bg-warning text-dark' :
                                                        'bg-secondary'}">

                                                    <c:out value="${v.estado}" />
                                                </span>
                                            </td>

                                            <td>
                                                <a
                                                    href="${pageContext.request.contextPath}/vehiculoPropietario?accion=editar&idVehiculo=${v.idVehiculo}"
                                                    class="btn btn-outline-primary btn-sm">
                                                    Editar
                                                </a>

                                                <form
                                                    action="${pageContext.request.contextPath}/vehiculoPropietario"
                                                    method="post"
                                                    class="d-inline">

                                                    <input
                                                        type="hidden"
                                                        name="accion"
                                                        value="desactivar"
                                                        >

                                                    <input
                                                        type="hidden"
                                                        name="idVehiculo"
                                                        value="${v.idVehiculo}"
                                                        >

                                                    <button
                                                        type="submit"
                                                        class="btn btn-outline-danger btn-sm"
                                                        onclick="return confirm('¿Deseas desactivar este vehículo?');">
                                                        Desactivar
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>

                <div class="mb-3">
                    <h2 class="h4 mb-1">Solicitudes de reserva</h2>

                    <p class="text-muted mb-0">
                        Reservas realizadas sobre tus vehículos.
                    </p>
                </div>

                <c:choose>

                    <c:when test="${empty listaReservas}">
                        <div class="alert alert-info">
                            No hay reservas registradas para tus vehículos.
                        </div>
                    </c:when>

                    <c:otherwise>
                        <div class="table-responsive">

                            <table class="table table-striped table-hover align-middle">
                                <thead class="table-dark">
                                    <tr>
                                        <th>ID</th>
                                        <th>Cliente</th>
                                        <th>Vehículo</th>
                                        <th>Fecha de inicio</th>
                                        <th>Fecha de fin</th>
                                        <th>Mensaje</th>
                                        <th>Estado</th>
                                        <th>Acciones</th>
                                    </tr>
                                </thead>

                                <tbody>
                                    <c:forEach var="r" items="${listaReservas}">
                                        <tr>
                                            <td>
                                                <c:out value="${r.idReserva}" />
                                            </td>

                                            <td>
                                                <c:out value="${r.nombresUsuario}" />
                                                <c:out value="${r.apellidosUsuario}" />
                                            </td>

                                            <td>
                                                <c:out value="${r.nombreVehiculo}" />
                                            </td>

                                            <td>
                                                <c:out value="${r.fechaInicio}" />
                                            </td>

                                            <td>
                                                <c:out value="${r.fechaFin}" />
                                            </td>

                                            <td>
                                                <c:choose>
                                                    <c:when test="${empty r.mensaje}">
                                                        —
                                                    </c:when>

                                                    <c:otherwise>
                                                        <c:out value="${r.mensaje}" />
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>

                                            <td>
                                                <span class="badge
                                                      ${r.estadoReserva == 'Pendiente' ? 'bg-warning text-dark' :
                                                        r.estadoReserva == 'Aceptada' ? 'bg-success' :
                                                        r.estadoReserva == 'Rechazada' ? 'bg-danger' :
                                                        r.estadoReserva == 'Cancelada' ? 'bg-secondary' :
                                                        'bg-dark'}">

                                                    <c:out value="${r.estadoReserva}" />
                                                </span>
                                            </td>

                                            <td>
                                                <c:choose>

                                                    <c:when test="${r.estadoReserva == 'Pendiente'}">

                                                        <form
                                                            action="${pageContext.request.contextPath}/propietario"
                                                            method="post"
                                                            class="d-inline">

                                                            <input
                                                                type="hidden"
                                                                name="idReserva"
                                                                value="${r.idReserva}"
                                                                >

                                                            <input
                                                                type="hidden"
                                                                name="estado"
                                                                value="Aceptada"
                                                                >

                                                            <button
                                                                type="submit"
                                                                class="btn btn-success btn-sm">
                                                                Aceptar
                                                            </button>
                                                        </form>

                                                        <form
                                                            action="${pageContext.request.contextPath}/propietario"
                                                            method="post"
                                                            class="d-inline ms-1">

                                                            <input
                                                                type="hidden"
                                                                name="idReserva"
                                                                value="${r.idReserva}"
                                                                >

                                                            <input
                                                                type="hidden"
                                                                name="estado"
                                                                value="Rechazada"
                                                                >

                                                            <button
                                                                type="submit"
                                                                class="btn btn-danger btn-sm">
                                                                Rechazar
                                                            </button>
                                                        </form>

                                                    </c:when>

                                                    <c:otherwise>
                                                        <span class="text-muted">
                                                            Procesada
                                                        </span>
                                                    </c:otherwise>

                                                </c:choose>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>

            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>