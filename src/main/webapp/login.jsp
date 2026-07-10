<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <%
        request.setAttribute("title", "DOM - Iniciar sesión");
        request.setAttribute("page", "login");
    %>
    <jsp:include page="includes/head.jsp" />
</head>
<body>

<jsp:include page="includes/header.jsp" />

<section class="py-5 bg-light">
    <div class="container">
        <div class="text-center mb-5">
            <h1 class="fw-bold">Iniciar sesión</h1>
            <p class="lead">Accede con tu correo y contraseña.</p>
        </div>

        <div class="row justify-content-center">
            <div class="col-md-5">

                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>

                <form action="login" method="post">
                    <div class="mb-3">
                        <label class="form-label">Correo electrónico</label>
                        <input type="email" name="correo" class="form-control" placeholder="tu@correo.com" required autofocus>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Contraseña</label>
                        <input type="password" name="password" class="form-control" placeholder="Tu contraseña" required>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">Ingresar</button>
                </form>

                <p class="mt-3 text-center">
                    ¿No tienes cuenta? <a href="registro.jsp">Regístrate aquí</a>
                </p>

            </div>
        </div>
    </div>
</section>

<jsp:include page="includes/footer.jsp" />
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
