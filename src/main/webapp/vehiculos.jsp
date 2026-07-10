<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <%
            request.setAttribute("title", "DOMINIC - Vehículos");
        %>

        <jsp:include page="includes/head.jsp" />
    </head>

    <body>

        <%
            request.setAttribute("page", "vehiculos");
        %>

        <jsp:include page="includes/header.jsp" />

        <section class="py-5 bg-light">
            <div class="container">

                <div class="text-center mb-5">
                    <h1 class="fw-bold">Nuestros vehículos</h1>

                    <p class="lead">
                        Encuentra el vehículo ideal para tu próximo viaje.
                    </p>
                </div>

                <c:choose>

                    <c:when test="${empty listaVehiculos}">
                        <div class="alert alert-info text-center">
                            No hay vehículos disponibles actualmente.
                        </div>
                    </c:when>

                    <c:otherwise>
                        <div class="row g-4">

                            <c:forEach var="vehiculo"
                                       items="${listaVehiculos}">

                                <div class="col-12 col-md-6 col-lg-4">

                                    <div class="card h-100 shadow-sm">

                                        <img
                                            src="<c:out value='${vehiculo.imagen}' />"
                                            class="card-img-top"
                                            alt="<c:out value='${vehiculo.nombre}' />"
                                        >

                                        <div class="card-body d-flex flex-column">

                                            <h5 class="card-title">
                                                <c:out value="${vehiculo.nombre}" />
                                            </h5>

                                            <p class="mb-1">
                                                <strong>Marca:</strong>

                                                <c:out value="${vehiculo.marca}" />
                                            </p>

                                            <p class="mb-1">
                                                <strong>Modelo:</strong>

                                                <c:out value="${vehiculo.modelo}" />
                                            </p>

                                            <p class="mb-1">
                                                <strong>Año:</strong>

                                                <c:out value="${vehiculo.anio}" />
                                            </p>

                                            <p class="mb-3">
                                                <strong>Precio por día:</strong>

                                                S/
                                                <fmt:formatNumber
                                                    value="${vehiculo.precioDia}"
                                                    minFractionDigits="2"
                                                    maxFractionDigits="2"
                                                />
                                            </p>

                                            <p class="card-text">
                                                <c:out value="${vehiculo.descripcion}" />
                                            </p>

                                            <a
                                                href="${pageContext.request.contextPath}/reserva?idVehiculo=${vehiculo.idVehiculo}"
                                                class="btn btn-primary mt-auto"
                                            >
                                                Reservar
                                            </a>

                                        </div>
                                    </div>
                                </div>

                            </c:forEach>
                        </div>
                    </c:otherwise>

                </c:choose>
            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js">
        </script>

    </body>
</html>