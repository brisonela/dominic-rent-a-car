<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="home">DOMINIC</a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#menuPrincipal"
                aria-controls="menuPrincipal" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="menuPrincipal">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link ${page == 'inicio' ? 'active' : ''}" href="home">Inicio</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${page == 'nosotros' ? 'active' : ''}" href="about.jsp">Nosotros</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${page == 'vehiculos' ? 'active' : ''}" href="vehiculos">Vehículos</a>
                </li>

                <c:choose>
                    <c:when test="${not empty sessionScope.usuarioLogueado}">
                        <li class="nav-item">
                            <a class="nav-link ${page == 'reserva' ? 'active' : ''}" href="reserva">Reserva</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${page == 'misReservas' ? 'active' : ''}" href="misReservas">Mis Reservas</a>
                        </li>
                        <c:if test="${sessionScope.rolUsuario == 2 || sessionScope.rolUsuario == 3}">
                            <li class="nav-item">
                                <a class="nav-link ${page == 'propietario' ? 'active' : ''}" href="propietario">Propietario</a>
                            </li>
                        </c:if>
                        <c:if test="${sessionScope.rolUsuario == 3}">
                            <li class="nav-item">
                                <a class="nav-link ${page == 'admin' ? 'active' : ''}" href="admin">Admin</a>
                            </li>
                        </c:if>
                        <li class="nav-item">
                            <a class="nav-link" href="logout">
                                Salir (${sessionScope.usuarioLogueado.nombres})
                            </a>
                        </li>
                    </c:when>
                    <c:otherwise>
                        <li class="nav-item">
                            <a class="nav-link ${page == 'reserva' ? 'active' : ''}" href="reserva">Reserva</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${page == 'registro' ? 'active' : ''}" href="registro.jsp">Registro</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link ${page == 'login' ? 'active' : ''}" href="login.jsp">Iniciar sesión</a>
                        </li>
                    </c:otherwise>
                </c:choose>
            </ul>
        </div>
    </div>
</nav>
