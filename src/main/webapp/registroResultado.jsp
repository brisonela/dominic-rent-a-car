<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <jsp:include page="includes/head.jsp" />
</head>
<body>

<jsp:include page="includes/header.jsp" />

<section class="py-5 bg-light">
    <div class="container">
        <div class="card shadow-sm">
            <div class="card-body">
                <h1 class="fw-bold mb-4">¡Registro exitoso!</h1>

                <p><strong>Nombres:</strong> ${nombres}</p>
                <p><strong>Apellidos:</strong> ${apellidos}</p>
                <p><strong>Correo:</strong> ${correo}</p>
                <p><strong>Teléfono:</strong> ${telefono}</p>
                <p><strong>Dirección:</strong> ${direccion}</p>

                <div class="alert alert-success mt-4">
                    Tu cuenta ha sido creada correctamente. Ya puedes iniciar sesión.
                </div>

                <a href="login.jsp" class="btn btn-primary me-2">Iniciar sesión</a>
                <a href="registro.jsp" class="btn btn-outline-secondary">Registrar otro usuario</a>
            </div>
        </div>
    </div>
</section>

<jsp:include page="includes/footer.jsp" />

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
<script src="js/main.js"></script>

</body>
</html>