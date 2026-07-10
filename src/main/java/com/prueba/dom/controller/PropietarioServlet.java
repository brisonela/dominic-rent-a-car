package com.prueba.dom.controller;

import com.prueba.dom.dao.ReservaDAO;
import com.prueba.dom.dao.VehiculoDAO;
import com.prueba.dom.model.Usuario;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(
        name = "PropietarioServlet",
        urlPatterns = {"/propietario"}
)
public class PropietarioServlet extends HttpServlet {

    private final ReservaDAO reservaDAO = new ReservaDAO();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        if (!verificarAcceso(request, response)) {
            return;
        }

        HttpSession session = request.getSession(false);

        Usuario usuario =
                (Usuario) session.getAttribute("usuarioLogueado");

        int idUsuario = usuario.getIdUsuario();
        int rol = (int) session.getAttribute("rolUsuario");

        request.setAttribute(
                "title",
                "DOMINIC - Panel Propietario"
        );

        request.setAttribute(
                "page",
                "propietario"
        );

        if (rol == 3) {
            request.setAttribute(
                    "listaReservas",
                    reservaDAO.listarTodas()
            );

            request.setAttribute(
                    "listaVehiculos",
                    vehiculoDAO.listarTodos()
            );

        } else {
            request.setAttribute(
                    "listaReservas",
                    reservaDAO.listarPorPropietario(idUsuario)
            );

            request.setAttribute(
                    "listaVehiculos",
                    vehiculoDAO.listarPorPropietario(idUsuario)
            );
        }

        request.getRequestDispatcher("/panelPropietario.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        if (!verificarAcceso(request, response)) {
            return;
        }

        HttpSession session = request.getSession(false);

        Usuario usuario =
                (Usuario) session.getAttribute("usuarioLogueado");

        int rol = (int) session.getAttribute("rolUsuario");

        String idReservaTexto =
                request.getParameter("idReserva");

        String estado =
                request.getParameter("estado");

        if (idReservaTexto == null
                || idReservaTexto.trim().isEmpty()
                || estado == null
                || estado.trim().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=datos"
            );

            return;
        }

        int idReserva;

        try {
            idReserva = Integer.parseInt(idReservaTexto);

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=id"
            );

            return;
        }

        boolean actualizado;

        if (rol == 3) {
            actualizado =
                    reservaDAO.actualizarEstado(
                            idReserva,
                            estado
                    );

        } else {
            actualizado =
                    reservaDAO.actualizarEstadoPorPropietario(
                            idReserva,
                            usuario.getIdUsuario(),
                            estado
                    );
        }

        if (!actualizado) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=actualizacion"
            );

            return;
        }

        response.sendRedirect(
                request.getContextPath()
                + "/propietario?ok=actualizado"
        );
    }

    private boolean verificarAcceso(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        HttpSession session =
                request.getSession(false);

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

        Object rolObjeto =
                session.getAttribute("rolUsuario");

        if (!(rolObjeto instanceof Integer)) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/home"
            );

            return false;
        }

        int rol = (int) rolObjeto;

        if (rol != 2 && rol != 3) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/home"
            );

            return false;
        }

        return true;
    }
}