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
                <h1 class="fw-bold mb-4">¡Reserva registrada!</h1>

                <p><strong>Fecha inicio:</strong> ${fechaInicio}</p>
                <p><strong>Fecha fin:</strong> ${fechaFin}</p>
                <p><strong>Mensaje:</strong> ${not empty mensaje ? mensaje : '—'}</p>

                <div class="alert alert-success mt-4">
                    Tu reserva está en estado <strong>Pendiente</strong>. El propietario la revisará pronto.
                </div>

                <a href="misReservas" class="btn btn-primary me-2">Ver mis reservas</a>
                <a href="reserva" class="btn btn-outline-secondary">Nueva reserva</a>
            </div>
        </div>
    </div>
</section>

<jsp:include page="includes/footer.jsp" />
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
