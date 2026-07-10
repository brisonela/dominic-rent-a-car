package com.prueba.dom.controller;

import com.prueba.dom.dao.ReservaDAO;
import com.prueba.dom.dao.VehiculoDAO;
import com.prueba.dom.model.Reserva;
import com.prueba.dom.model.Usuario;
import com.prueba.dom.model.Vehiculo;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "ReservaServlet", urlPatterns = {"/reserva"})
public class ReservaServlet extends HttpServlet {

    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final ReservaDAO reservaDAO = new ReservaDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        if (!verificarSesion(request, response)) {
            return;
        }

        request.setCharacterEncoding("UTF-8");

        request.setAttribute("title", "DOMINIC - Reserva");
        request.setAttribute("page", "reserva");
        request.setAttribute(
                "listaVehiculos",
                vehiculoDAO.obtenerVehiculos()
        );

        String parametroIdVehiculo
                = request.getParameter("idVehiculo");

        if (parametroIdVehiculo != null
                && !parametroIdVehiculo.trim().isEmpty()) {

            try {
                int idVehiculo
                        = Integer.parseInt(parametroIdVehiculo);

                Vehiculo vehiculoSeleccionado
                        = vehiculoDAO.buscarPorId(idVehiculo);

                if (vehiculoSeleccionado != null
                        && "Disponible".equalsIgnoreCase(
                                vehiculoSeleccionado.getEstado()
                        )) {

                    request.setAttribute(
                            "vehiculoSeleccionado",
                            vehiculoSeleccionado
                    );

                    request.setAttribute(
                            "idVehiculoSeleccionado",
                            idVehiculo
                    );

                } else {
                    request.setAttribute(
                            "error",
                            "El vehículo seleccionado no está disponible."
                    );
                }

            } catch (NumberFormatException e) {
                request.setAttribute(
                        "error",
                        "El identificador del vehículo no es válido."
                );
            }
        }

        request.getRequestDispatcher("/reserva.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        if (!verificarSesion(request, response)) {
            return;
        }

        HttpSession session = request.getSession(false);

        Usuario usuario
                = (Usuario) session.getAttribute("usuarioLogueado");

        String parametroIdVehiculo
                = request.getParameter("idVehiculo");

        String fechaInicioTexto
                = request.getParameter("fechaInicio");

        String fechaFinTexto
                = request.getParameter("fechaFin");

        String mensaje
                = request.getParameter("mensaje");

        if (parametroIdVehiculo == null
                || parametroIdVehiculo.trim().isEmpty()
                || fechaInicioTexto == null
                || fechaInicioTexto.trim().isEmpty()
                || fechaFinTexto == null
                || fechaFinTexto.trim().isEmpty()) {

            mostrarFormularioConError(
                    request,
                    response,
                    "Debes completar el vehículo y las fechas."
            );

            return;
        }

        int idVehiculo;

        try {
            idVehiculo
                    = Integer.parseInt(parametroIdVehiculo);
        } catch (NumberFormatException e) {

            mostrarFormularioConError(
                    request,
                    response,
                    "El vehículo seleccionado no es válido."
            );

            return;
        }

        Vehiculo vehiculo
                = vehiculoDAO.buscarPorId(idVehiculo);

        if (vehiculo == null) {
            mostrarFormularioConError(
                    request,
                    response,
                    "El vehículo seleccionado no existe."
            );

            return;
        }

        if (!"Disponible".equalsIgnoreCase(
                vehiculo.getEstado()
        )) {
            mostrarFormularioConError(
                    request,
                    response,
                    "El vehículo seleccionado no está disponible."
            );

            return;
        }

        LocalDate fechaInicio;
        LocalDate fechaFin;

        try {
            fechaInicio
                    = LocalDate.parse(fechaInicioTexto);

            fechaFin
                    = LocalDate.parse(fechaFinTexto);

        } catch (DateTimeParseException e) {

            mostrarFormularioConError(
                    request,
                    response,
                    "Las fechas ingresadas no son válidas."
            );

            return;
        }

        LocalDate fechaActual = LocalDate.now();

        if (fechaInicio.isBefore(fechaActual)) {
            mostrarFormularioConError(
                    request,
                    response,
                    "La fecha de inicio no puede ser anterior a hoy."
            );

            return;
        }

        if (fechaFin.isBefore(fechaInicio)) {
            mostrarFormularioConError(
                    request,
                    response,
                    "La fecha final no puede ser anterior a la fecha de inicio."
            );

            return;
        }

        if (!reservaDAO.verificarDisponibilidad(
                idVehiculo,
                fechaInicioTexto,
                fechaFinTexto
        )) {

            mostrarFormularioConError(
                    request,
                    response,
                    "El vehículo ya tiene una reserva pendiente o aceptada "
                    + "dentro de las fechas seleccionadas."
            );

            return;
        }

        Reserva reserva = new Reserva();

        reserva.setIdUsuario(usuario.getIdUsuario());
        reserva.setIdVehiculo(idVehiculo);
        reserva.setFechaInicio(fechaInicioTexto);
        reserva.setFechaFin(fechaFinTexto);
        reserva.setMensaje(
                mensaje == null ? "" : mensaje.trim()
        );

        if (!reservaDAO.insertar(reserva)) {

            mostrarFormularioConError(
                    request,
                    response,
                    "No se pudo registrar la reserva. Intenta nuevamente."
            );

            return;
        }

        request.setAttribute(
                "title",
                "DOMINIC - Confirmación de Reserva"
        );

        request.setAttribute("page", "reserva");
        request.setAttribute("vehiculo", vehiculo);
        request.setAttribute(
                "fechaInicio",
                fechaInicioTexto
        );
        request.setAttribute(
                "fechaFin",
                fechaFinTexto
        );
        request.setAttribute(
                "mensaje",
                mensaje
        );

        request.getRequestDispatcher("/reservaResultado.jsp")
                .forward(request, response);
    }

    private void mostrarFormularioConError(
            HttpServletRequest request,
            HttpServletResponse response,
            String mensajeError
    ) throws ServletException, IOException {

        request.setAttribute(
                "title",
                "DOMINIC - Reserva"
        );

        request.setAttribute("page", "reserva");
        request.setAttribute("error", mensajeError);

        request.setAttribute(
                "listaVehiculos",
                vehiculoDAO.obtenerVehiculos()
        );

        String parametroIdVehiculo
                = request.getParameter("idVehiculo");

        if (parametroIdVehiculo != null
                && !parametroIdVehiculo.trim().isEmpty()) {

            try {
                int idVehiculo
                        = Integer.parseInt(parametroIdVehiculo);

                Vehiculo vehiculoSeleccionado
                        = vehiculoDAO.buscarPorId(idVehiculo);

                if (vehiculoSeleccionado != null) {
                    request.setAttribute(
                            "vehiculoSeleccionado",
                            vehiculoSeleccionado
                    );

                    request.setAttribute(
                            "idVehiculoSeleccionado",
                            idVehiculo
                    );
                }

            } catch (NumberFormatException e) {
                // El mensaje principal ya fue asignado.
            }
        }

        request.getRequestDispatcher("/reserva.jsp")
                .forward(request, response);
    }

    private boolean verificarSesion(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        HttpSession session
                = request.getSession(false);

        if (session == null
                || session.getAttribute(
                        "usuarioLogueado"
                ) == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/login.jsp"
            );

            return false;
        }

        return true;
    }
}
