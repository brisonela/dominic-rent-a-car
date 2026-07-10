<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <%
            request.setAttribute(
                    "title",
                    "DOMINIC Rent a Car - Alquiler de vehículos"
            );
        %>

        <jsp:include page="includes/head.jsp" />

        <style>
            .hero-section {
                min-height: 560px;
                display: flex;
                align-items: center;
                background:
                    linear-gradient(
                        90deg,
                        rgba(248, 249, 250, 1) 0%,
                        rgba(248, 249, 250, 0.96) 45%,
                        rgba(248, 249, 250, 0.80) 100%
                    );
            }

            .hero-title {
                font-size: clamp(2.5rem, 5vw, 4.5rem);
                line-height: 1.05;
                letter-spacing: -0.04em;
            }

            .hero-image {
                width: 100%;
                min-height: 420px;
                object-fit: cover;
                border-radius: 1.25rem;
            }

            .feature-card {
                border: 0;
                border-radius: 1rem;
                transition:
                    transform 0.2s ease,
                    box-shadow 0.2s ease;
            }

            .feature-card:hover {
                transform: translateY(-6px);
                box-shadow: 0 1rem 2rem rgba(0, 0, 0, 0.10);
            }

            .feature-icon {
                width: 52px;
                height: 52px;
                display: flex;
                align-items: center;
                justify-content: center;
                border-radius: 50%;
                background-color: #0d6efd;
                color: #ffffff;
                font-size: 1.25rem;
                font-weight: 700;
            }

            .process-number {
                width: 42px;
                height: 42px;
                display: inline-flex;
                align-items: center;
                justify-content: center;
                border-radius: 50%;
                background-color: #212529;
                color: #ffffff;
                font-weight: 700;
            }

            .cta-section {
                border-radius: 1.25rem;
                background-color: #212529;
                color: #ffffff;
            }

            @media (max-width: 767.98px) {
                .hero-section {
                    min-height: auto;
                }

                .hero-image {
                    min-height: 280px;
                    margin-top: 2rem;
                }
            }
        </style>
    </head>

    <body>

        <jsp:include page="includes/header.jsp" />

        <!-- Sección principal -->
        <section class="hero-section py-5">
            <div class="container py-lg-5">
                <div class="row align-items-center g-5">

                    <div class="col-12 col-lg-6">

                        <span class="badge bg-primary-subtle text-primary px-3 py-2 mb-3">
                            Alquiler de vehículos en Lima
                        </span>

                        <h1 class="hero-title fw-bold mb-4">
                            Tu próximo viaje comienza con el vehículo adecuado
                        </h1>

                        <p class="lead text-secondary mb-4">
                            Encuentra vehículos disponibles, compara precios y
                            realiza tu reserva de forma rápida, segura y
                            centralizada con DOMINIC Rent a Car.
                        </p>

                        <div class="d-flex flex-column flex-sm-row gap-3">

                            <a
                                href="${pageContext.request.contextPath}/vehiculos"
                                class="btn btn-primary btn-lg px-4">
                                Ver vehículos disponibles
                            </a>

                            <a
                                href="${pageContext.request.contextPath}/registro.jsp"
                                class="btn btn-outline-dark btn-lg px-4">
                                Crear una cuenta
                            </a>

                        </div>

                        <div class="row mt-5 g-3">

                            <div class="col-4">
                                <div class="fw-bold fs-4">100 %</div>
                                <small class="text-secondary">
                                    Gestión digital
                                </small>
                            </div>

                            <div class="col-4">
                                <div class="fw-bold fs-4">24/7</div>
                                <small class="text-secondary">
                                    Consulta en línea
                                </small>
                            </div>

                            <div class="col-4">
                                <div class="fw-bold fs-4">3 pasos</div>
                                <small class="text-secondary">
                                    Para reservar
                                </small>
                            </div>

                        </div>
                    </div>

                    <div class="col-12 col-lg-6 text-center">
                        <img
                            src="${pageContext.request.contextPath}/img/inicio.jpg"
                            alt="Vehículo disponible para alquiler"
                            class="hero-image shadow-lg"
                        >
                    </div>

                </div>
            </div>
        </section>

        <!-- Beneficios -->
        <section class="py-5">
            <div class="container py-lg-4">

                <div class="text-center mb-5">
                    <span class="text-primary fw-semibold">
                        ¿Por qué elegir DOMINIC?
                    </span>

                    <h2 class="fw-bold mt-2">
                        Una experiencia de alquiler más simple
                    </h2>

                    <p class="text-secondary mx-auto" style="max-width: 700px;">
                        Centralizamos la búsqueda, reserva y gestión de vehículos
                        para ofrecer un proceso claro tanto para clientes como
                        para propietarios.
                    </p>
                </div>

                <div class="row g-4">

                    <div class="col-12 col-md-4">
                        <div class="card feature-card h-100 shadow-sm">
                            <div class="card-body p-4">

                                <div class="feature-icon mb-4">
                                    01
                                </div>

                                <h3 class="h5 fw-bold">
                                    Vehículos disponibles
                                </h3>

                                <p class="text-secondary mb-0">
                                    Consulta marca, modelo, año, precio diario y
                                    características antes de realizar tu reserva.
                                </p>

                            </div>
                        </div>
                    </div>

                    <div class="col-12 col-md-4">
                        <div class="card feature-card h-100 shadow-sm">
                            <div class="card-body p-4">

                                <div class="feature-icon mb-4">
                                    02
                                </div>

                                <h3 class="h5 fw-bold">
                                    Reservas organizadas
                                </h3>

                                <p class="text-secondary mb-0">
                                    Selecciona fechas, valida disponibilidad y
                                    consulta el estado de tus solicitudes desde
                                    un solo lugar.
                                </p>

                            </div>
                        </div>
                    </div>

                    <div class="col-12 col-md-4">
                        <div class="card feature-card h-100 shadow-sm">
                            <div class="card-body p-4">

                                <div class="feature-icon mb-4">
                                    03
                                </div>

                                <h3 class="h5 fw-bold">
                                    Gestión para propietarios
                                </h3>

                                <p class="text-secondary mb-0">
                                    Registra vehículos, actualiza precios,
                                    controla su disponibilidad y gestiona las
                                    solicitudes recibidas.
                                </p>

                            </div>
                        </div>
                    </div>

                </div>
            </div>
        </section>

        <!-- Cómo funciona -->
        <section class="py-5 bg-light">
            <div class="container py-lg-4">

                <div class="row align-items-center g-5">

                    <div class="col-12 col-lg-5">

                        <span class="text-primary fw-semibold">
                            Proceso de reserva
                        </span>

                        <h2 class="fw-bold mt-2 mb-3">
                            Reserva tu vehículo en tres pasos
                        </h2>

                        <p class="text-secondary">
                            El sistema valida las fechas seleccionadas para
                            evitar cruces con otras reservas pendientes o
                            aceptadas.
                        </p>

                        <a
                            href="${pageContext.request.contextPath}/vehiculos"
                            class="btn btn-dark mt-2">
                            Comenzar ahora
                        </a>

                    </div>

                    <div class="col-12 col-lg-7">

                        <div class="d-flex gap-3 mb-4">
                            <span class="process-number">1</span>

                            <div>
                                <h3 class="h5 fw-bold mb-1">
                                    Elige un vehículo
                                </h3>

                                <p class="text-secondary mb-0">
                                    Revisa el catálogo y compara las opciones
                                    disponibles.
                                </p>
                            </div>
                        </div>

                        <div class="d-flex gap-3 mb-4">
                            <span class="process-number">2</span>

                            <div>
                                <h3 class="h5 fw-bold mb-1">
                                    Selecciona tus fechas
                                </h3>

                                <p class="text-secondary mb-0">
                                    Indica el inicio y fin del alquiler para
                                    comprobar la disponibilidad.
                                </p>
                            </div>
                        </div>

                        <div class="d-flex gap-3">
                            <span class="process-number">3</span>

                            <div>
                                <h3 class="h5 fw-bold mb-1">
                                    Envía tu solicitud
                                </h3>

                                <p class="text-secondary mb-0">
                                    Consulta el estado de la reserva desde tu
                                    cuenta y cancélala cuando corresponda.
                                </p>
                            </div>
                        </div>

                    </div>

                </div>
            </div>
        </section>

        <!-- Llamado final -->
        <section class="py-5">
            <div class="container">

                <div class="cta-section p-4 p-md-5">

                    <div class="row align-items-center g-4">

                        <div class="col-12 col-lg-8">

                            <span class="text-info fw-semibold">
                                DOMINIC Rent a Car
                            </span>

                            <h2 class="fw-bold mt-2">
                                Encuentra el vehículo que necesitas
                            </h2>

                            <p class="text-white-50 mb-0">
                                Explora el catálogo, revisa los precios y realiza
                                tu solicitud de alquiler desde cualquier
                                dispositivo.
                            </p>

                        </div>

                        <div class="col-12 col-lg-4 text-lg-end">

                            <a
                                href="${pageContext.request.contextPath}/vehiculos"
                                class="btn btn-light btn-lg px-4">
                                Explorar vehículos
                            </a>

                        </div>

                    </div>
                </div>
            </div>
        </section>

        <jsp:include page="includes/footer.jsp" />

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/main.js"></script>

    </body>
</html>