<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <%
            request.setAttribute("title", "DOMINIC - Contacto");
        %>
        <jsp:include page="includes/head.jsp" />
    </head>
    <body>

        <%
            request.setAttribute("page", "contacto");
        %>
        <jsp:include page="includes/header.jsp" />

        <section class="py-5 bg-light">
            <div class="container">
                <div class="text-center mb-5">
                    <h1 class="fw-bold">Contáctanos</h1>
                    <p class="lead">Déjanos tus datos y te responderemos pronto.</p>
                </div>

                <div class="row">
                    <div class="col-md-6">
                        <form>
                            <div class="mb-3">
                                <label for="nombre" class="form-label">Nombre</label>
                                <input type="text" class="form-control" id="nombre" placeholder="Ingresa tu nombre">
                            </div>

                            <div class="mb-3">
                                <label for="correo" class="form-label">Correo</label>
                                <input type="email" class="form-control" id="correo" placeholder="Ingresa tu correo">
                            </div>

                            <div class="mb-3">
                                <label for="mensaje" class="form-label">Mensaje</label>
                                <textarea class="form-control" id="mensaje" rows="5" placeholder="Escribe tu mensaje"></textarea>
                            </div>

                            <button type="submit" class="btn btn-primary">Enviar</button>
                        </form>
                    </div>

                    <div class="col-md-6">
                        <h4>Información de contacto</h4>
                        <p><strong>Dirección:</strong> Av. Principal 123</p>
                        <p><strong>Teléfono:</strong> +51 999 999 999</p>
                        <p><strong>Correo:</strong> contacto@dom.com</p>
                    </div>
                </div>
            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
        <script src="js/main.js"></script>
    </body>
</html>