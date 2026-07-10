<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <%
            request.setAttribute("title", "DOMINIC - Nosotros");
        %>
        <jsp:include page="includes/head.jsp" />
    </head>
    <body>

        <%
            request.setAttribute("page", "nosotros");
        %>
        <jsp:include page="includes/header.jsp" />

        <section class="py-5 bg-light">
            <div class="container">
                <div class="text-center mb-5">
                    <h1 class="fw-bold">Sobre nosotros</h1>
                    <p class="lead">Conoce más sobre nuestra empresa y lo que ofrecemos.</p>
                </div>

                <div class="row">
                    <div class="col-md-6">
                        <h3>Misión</h3>
                        <p>
                            Brindar soluciones de movilidad con una propuesta moderna, confiable y orientada a las necesidades del cliente.
                        </p>
                    </div>
                    <div class="col-md-6">
                        <h3>Visión</h3>
                        <p>
                            Ser una empresa reconocida por su calidad de atención, innovación y confianza en el sector automotriz.
                        </p>
                    </div>
                </div>
            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
        <script src="js/main.js"></script>
    </body>
</html>