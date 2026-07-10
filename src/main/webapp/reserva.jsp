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
                    <h1 class="fw-bold">Reserva tu vehículo</h1>
                    <p class="lead">
                        Completa el formulario para enviar tu solicitud.
                    </p>
                </div>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger">
                        <c:out value="${error}" />
                    </div>
                </c:if>

                <div class="row justify-content-center">
                    <div class="col-12 col-lg-8">

                        <c:if test="${not empty vehiculoSeleccionado}">
                            <div class="card mb-4 shadow-sm">
                                <div class="row g-0">

                                    <div class="col-md-4">
                                        <img
                                            src="<c:out value='${vehiculoSeleccionado.imagen}' />"
                                            class="img-fluid rounded-start h-100 w-100"
                                            style="object-fit: cover;"
                                            alt="<c:out value='${vehiculoSeleccionado.nombre}' />"
                                        >
                                    </div>

                                    <div class="col-md-8">
                                        <div class="card-body">

                                            <h5 class="card-title">
                                                <c:out value="${vehiculoSeleccionado.nombre}" />
                                            </h5>

                                            <p class="mb-1">
                                                <strong>Marca:</strong>
                                                <c:out value="${vehiculoSeleccionado.marca}" />
                                            </p>

                                            <p class="mb-1">
                                                <strong>Modelo:</strong>
                                                <c:out value="${vehiculoSeleccionado.modelo}" />
                                            </p>

                                            <p class="mb-1">
                                                <strong>Año:</strong>
                                                <c:out value="${vehiculoSeleccionado.anio}" />
                                            </p>

                                            <p class="mb-0">
                                                <strong>Precio por día:</strong>
                                                S/
                                                <fmt:formatNumber
                                                    value="${vehiculoSeleccionado.precioDia}"
                                                    minFractionDigits="2"
                                                    maxFractionDigits="2"
                                                />
                                            </p>

                                        </div>
                                    </div>
                                </div>
                            </div>
                        </c:if>

                        <form
                            action="${pageContext.request.contextPath}/reserva"
                            method="post"
                        >

                            <div class="mb-3">
                                <label for="idVehiculo" class="form-label">
                                    Vehículo
                                </label>

                                <select
                                    id="idVehiculo"
                                    name="idVehiculo"
                                    class="form-select"
                                    required
                                >

                                    <option value="">
                                        Selecciona un vehículo
                                    </option>

                                    <c:forEach var="v" items="${listaVehiculos}">
                                        <option
                                            value="${v.idVehiculo}"
                                            <c:if test="${v.idVehiculo == idVehiculoSeleccionado}">
                                                selected
                                            </c:if>
                                        >
                                            <c:out value="${v.nombre}" />
                                            -
                                            <c:out value="${v.marca}" />
                                            <c:out value="${v.modelo}" />
                                            -
                                            S/
                                            <fmt:formatNumber
                                                value="${v.precioDia}"
                                                minFractionDigits="2"
                                                maxFractionDigits="2"
                                            />
                                            por día
                                        </option>
                                    </c:forEach>

                                </select>
                            </div>

                            <div class="row">

                                <div class="col-md-6 mb-3">
                                    <label
                                        for="fechaInicio"
                                        class="form-label"
                                    >
                                        Fecha de inicio
                                    </label>

                                    <input
                                        type="date"
                                        id="fechaInicio"
                                        name="fechaInicio"
                                        class="form-control"
                                        value="<c:out value='${param.fechaInicio}' />"
                                        required
                                    >
                                </div>

                                <div class="col-md-6 mb-3">
                                    <label
                                        for="fechaFin"
                                        class="form-label"
                                    >
                                        Fecha de fin
                                    </label>

                                    <input
                                        type="date"
                                        id="fechaFin"
                                        name="fechaFin"
                                        class="form-control"
                                        value="<c:out value='${param.fechaFin}' />"
                                        required
                                    >
                                </div>

                            </div>

                            <div class="mb-3">
                                <label
                                    for="mensaje"
                                    class="form-label"
                                >
                                    Mensaje adicional
                                </label>

                                <textarea
                                    id="mensaje"
                                    name="mensaje"
                                    class="form-control"
                                    rows="4"
                                    maxlength="250"
                                    placeholder="Alguna indicación especial..."
                                ><c:out value="${param.mensaje}" /></textarea>

                                <div class="form-text">
                                    Máximo 250 caracteres.
                                </div>
                            </div>

                            <button
                                type="submit"
                                class="btn btn-primary w-100"
                            >
                                Enviar reserva
                            </button>

                        </form>
                    </div>
                </div>
            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script>
            document.addEventListener("DOMContentLoaded", function () {
                const fechaInicio = document.getElementById("fechaInicio");
                const fechaFin = document.getElementById("fechaFin");

                const hoy = new Date();
                const anio = hoy.getFullYear();
                const mes = String(hoy.getMonth() + 1).padStart(2, "0");
                const dia = String(hoy.getDate()).padStart(2, "0");
                const fechaMinima = anio + "-" + mes + "-" + dia;

                fechaInicio.min = fechaMinima;
                fechaFin.min = fechaMinima;

                fechaInicio.addEventListener("change", function () {
                    fechaFin.min = fechaInicio.value || fechaMinima;

                    if (
                        fechaFin.value &&
                        fechaFin.value < fechaInicio.value
                    ) {
                        fechaFin.value = fechaInicio.value;
                    }
                });
            });
        </script>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>