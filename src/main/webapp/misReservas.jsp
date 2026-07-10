<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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

                <div class="text-center mb-4">
                    <h1 class="fw-bold">Mis Reservas</h1>
                    <p class="lead">
                        Consulta el estado de tus solicitudes y cancela las que aún sean válidas.
                    </p>
                </div>

                <c:if test="${param.ok == 'cancelada'}">
                    <div class="alert alert-success alert-dismissible fade show">
                        La reserva fue cancelada correctamente.

                        <button
                            type="button"
                            class="btn-close"
                            data-bs-dismiss="alert"
                            aria-label="Cerrar">
                        </button>
                    </div>
                </c:if>

                <c:if test="${param.error == 'accion'}">
                    <div class="alert alert-danger">
                        La acción solicitada no es válida.
                    </div>
                </c:if>

                <c:if test="${param.error == 'id'}">
                    <div class="alert alert-danger">
                        El identificador de la reserva no es válido.
                    </div>
                </c:if>

                <c:if test="${param.error == 'cancelacion'}">
                    <div class="alert alert-danger">
                        No se pudo cancelar la reserva. Puede que ya haya sido procesada, haya iniciado o no pertenezca a tu usuario.
                    </div>
                </c:if>

                <c:choose>

                    <c:when test="${empty listaReservas}">
                        <div class="alert alert-info">
                            No tienes reservas registradas.

                            <a
                                href="${pageContext.request.contextPath}/reserva"
                                class="alert-link">
                                Reserva un vehículo
                            </a>.
                        </div>
                    </c:when>

                    <c:otherwise>
                        <div class="table-responsive">

                            <table class="table table-striped table-hover align-middle">
                                <thead class="table-dark">
                                    <tr>
                                        <th>ID</th>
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
                                                      r.estadoReserva == 'Finalizada' ? 'bg-dark' :
                                                      'bg-secondary'}">

                                                    <c:out value="${r.estadoReserva}" />
                                                </span>
                                            </td>

                                            <td>
                                                <c:choose>

                                                    <c:when test="${r.estadoReserva == 'Pendiente'
                                                                  || r.estadoReserva == 'Aceptada'}">

                                                        <form
                                                            action="${pageContext.request.contextPath}/misReservas"
                                                            method="post"
                                                            class="d-inline">

                                                            <input
                                                                type="hidden"
                                                                name="accion"
                                                                value="cancelar"
                                                            >

                                                            <input
                                                                type="hidden"
                                                                name="idReserva"
                                                                value="${r.idReserva}"
                                                            >

                                                            <button
                                                                type="submit"
                                                                class="btn btn-outline-danger btn-sm"
                                                                onclick="return confirm('¿Deseas cancelar esta reserva?');">
                                                                Cancelar
                                                            </button>
                                                        </form>

                                                    </c:when>

                                                    <c:otherwise>
                                                        <span class="text-muted">
                                                            Sin acciones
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

                <a
                    href="${pageContext.request.contextPath}/reserva"
                    class="btn btn-primary mt-3">
                    Nueva reserva
                </a>

            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>