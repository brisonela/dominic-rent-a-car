<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <%
            request.setAttribute("title", "DOM - Registro");
        %>
        <jsp:include page="includes/head.jsp" />
    </head>
    <body>

        <%
            request.setAttribute("page", "registro");
        %>
        <jsp:include page="includes/header.jsp" />

        <section class="py-5 bg-light">
            <div class="container">
                <div class="text-center mb-5">
                    <h1 class="fw-bold">Registro de usuario</h1>
                    <p class="lead">Completa tus datos para crear tu cuenta.</p>
                </div>               

                <% if (request.getAttribute("error") != null) {%>
                <div class="alert alert-danger">
                    <%= request.getAttribute("error")%>
                </div>
                <% }%>

                <div class="row justify-content-center">
                    <div class="col-md-8">
                        <form action="registro" method="post">
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Nombres</label>
                                    <input type="text" name="nombres" class="form-control" placeholder="Ingresa tus nombres" required>
                                </div>

                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Apellidos</label>
                                    <input type="text" name="apellidos" class="form-control" placeholder="Ingresa tus apellidos" required>
                                </div>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Correo electrónico</label>
                                <input type="email" name="correo" class="form-control" placeholder="Ingresa tu correo" required>
                            </div>

                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Contraseña</label>
                                    <input type="password" name="password" class="form-control" placeholder="Ingresa tu contraseña" required>
                                </div>

                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Confirmar contraseña</label>
                                    <input type="password" name="confirmarPassword" class="form-control" placeholder="Repite tu contraseña" required>
                                </div>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Teléfono</label>
                                <input type="text" name="telefono" class="form-control" placeholder="Ingresa tu teléfono">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Dirección</label>
                                <input type="text" name="direccion" class="form-control" placeholder="Ingresa tu dirección">
                            </div>

                            <button type="submit" class="btn btn-primary w-100">
                                Registrarme
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
        <script src="js/main.js"></script>

    </body>
</html>