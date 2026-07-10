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
                    <h1 class="fw-bold">
                        <c:choose>
                            <c:when test="${modo == 'editar'}">
                                Editar vehículo
                            </c:when>

                            <c:otherwise>
                                Registrar vehículo
                            </c:otherwise>
                        </c:choose>
                    </h1>

                    <p class="lead">
                        Completa la información del vehículo.
                    </p>
                </div>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger">
                        <c:out value="${error}" />
                    </div>
                </c:if>

                <div class="row justify-content-center">
                    <div class="col-12 col-lg-8">

                        <form
                            action="${pageContext.request.contextPath}/vehiculoPropietario"
                            method="post"
                            class="card shadow-sm p-4"
                        >

                            <c:choose>
                                <c:when test="${modo == 'editar'}">
                                    <input
                                        type="hidden"
                                        name="accion"
                                        value="actualizar"
                                    >

                                    <input
                                        type="hidden"
                                        name="idVehiculo"
                                        value="${vehiculo.idVehiculo}"
                                    >
                                </c:when>

                                <c:otherwise>
                                    <input
                                        type="hidden"
                                        name="accion"
                                        value="crear"
                                    >
                                </c:otherwise>
                            </c:choose>

                            <div class="mb-3">
                                <label
                                    for="idCategoria"
                                    class="form-label"
                                >
                                    Categoría
                                </label>

                                <select
                                    id="idCategoria"
                                    name="idCategoria"
                                    class="form-select"
                                    required
                                >
                                    <option value="">
                                        Selecciona una categoría
                                    </option>

                                    <option
                                        value="1"
                                        ${vehiculo.idCategoria == 1 ? 'selected' : ''}
                                    >
                                        Sedán
                                    </option>

                                    <option
                                        value="2"
                                        ${vehiculo.idCategoria == 2 ? 'selected' : ''}
                                    >
                                        SUV
                                    </option>

                                    <option
                                        value="3"
                                        ${vehiculo.idCategoria == 3 ? 'selected' : ''}
                                    >
                                        Pickup
                                    </option>
                                </select>
                            </div>

                            <div class="mb-3">
                                <label
                                    for="nombre"
                                    class="form-label"
                                >
                                    Nombre comercial
                                </label>

                                <input
                                    type="text"
                                    id="nombre"
                                    name="nombre"
                                    class="form-control"
                                    maxlength="100"
                                    value="<c:out value='${vehiculo.nombre}' />"
                                    required
                                >
                            </div>

                            <div class="row">

                                <div class="col-md-6 mb-3">
                                    <label
                                        for="marca"
                                        class="form-label"
                                    >
                                        Marca
                                    </label>

                                    <input
                                        type="text"
                                        id="marca"
                                        name="marca"
                                        class="form-control"
                                        maxlength="50"
                                        value="<c:out value='${vehiculo.marca}' />"
                                        required
                                    >
                                </div>

                                <div class="col-md-6 mb-3">
                                    <label
                                        for="modelo"
                                        class="form-label"
                                    >
                                        Modelo
                                    </label>

                                    <input
                                        type="text"
                                        id="modelo"
                                        name="modelo"
                                        class="form-control"
                                        maxlength="50"
                                        value="<c:out value='${vehiculo.modelo}' />"
                                        required
                                    >
                                </div>

                            </div>

                            <div class="row">

                                <div class="col-md-4 mb-3">
                                    <label
                                        for="anio"
                                        class="form-label"
                                    >
                                        Año
                                    </label>

                                    <input
                                        type="number"
                                        id="anio"
                                        name="anio"
                                        class="form-control"
                                        min="1980"
                                        max="2030"
                                        value="<c:out value='${vehiculo.anio}' />"
                                        required
                                    >
                                </div>

                                <div class="col-md-4 mb-3">
                                    <label
                                        for="placa"
                                        class="form-label"
                                    >
                                        Placa
                                    </label>

                                    <input
                                        type="text"
                                        id="placa"
                                        name="placa"
                                        class="form-control text-uppercase"
                                        maxlength="20"
                                        value="<c:out value='${vehiculo.placa}' />"
                                        required
                                    >
                                </div>

                                <div class="col-md-4 mb-3">
                                    <label
                                        for="precioDia"
                                        class="form-label"
                                    >
                                        Precio por día
                                    </label>

                                    <input
                                        type="number"
                                        id="precioDia"
                                        name="precioDia"
                                        class="form-control"
                                        min="0.01"
                                        step="0.01"
                                        value="<c:out value='${vehiculo.precioDia}' />"
                                        required
                                    >
                                </div>

                            </div>

                            <div class="mb-3">
                                <label
                                    for="descripcion"
                                    class="form-label"
                                >
                                    Descripción
                                </label>

                                <textarea
                                    id="descripcion"
                                    name="descripcion"
                                    class="form-control"
                                    rows="4"
                                    maxlength="200"
                                ><c:out value="${vehiculo.descripcion}" /></textarea>
                            </div>

                            <div class="mb-3">
                                <label
                                    for="imagen"
                                    class="form-label"
                                >
                                    Ruta de imagen
                                </label>

                                <input
                                    type="text"
                                    id="imagen"
                                    name="imagen"
                                    class="form-control"
                                    maxlength="150"
                                    value="<c:out value='${vehiculo.imagen}' />"
                                    placeholder="img/auto1.jpg"
                                >

                                <div class="form-text">
                                    Por ahora usa una imagen existente dentro de la carpeta img.
                                </div>
                            </div>

                            <div class="mb-4">
                                <label
                                    for="estado"
                                    class="form-label"
                                >
                                    Estado
                                </label>

                                <select
                                    id="estado"
                                    name="estado"
                                    class="form-select"
                                    required
                                >
                                    <option
                                        value="Disponible"
                                        ${empty vehiculo.estado || vehiculo.estado == 'Disponible' ? 'selected' : ''}
                                    >
                                        Disponible
                                    </option>

                                    <option
                                        value="Mantenimiento"
                                        ${vehiculo.estado == 'Mantenimiento' ? 'selected' : ''}
                                    >
                                        Mantenimiento
                                    </option>

                                    <option
                                        value="Inactivo"
                                        ${vehiculo.estado == 'Inactivo' ? 'selected' : ''}
                                    >
                                        Inactivo
                                    </option>
                                </select>
                            </div>

                            <div class="d-flex gap-2">

                                <button
                                    type="submit"
                                    class="btn btn-primary"
                                >
                                    <c:choose>
                                        <c:when test="${modo == 'editar'}">
                                            Guardar cambios
                                        </c:when>

                                        <c:otherwise>
                                            Registrar vehículo
                                        </c:otherwise>
                                    </c:choose>
                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/propietario"
                                    class="btn btn-outline-secondary"
                                >
                                    Cancelar
                                </a>

                            </div>

                        </form>
                    </div>
                </div>
            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>