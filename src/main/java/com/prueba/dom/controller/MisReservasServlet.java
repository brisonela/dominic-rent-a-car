package com.prueba.dom.controller;

import com.prueba.dom.dao.ReservaDAO;
import com.prueba.dom.model.Usuario;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(
        name = "MisReservasServlet",
        urlPatterns = {"/misReservas"}
)
public class MisReservasServlet extends HttpServlet {

    private final ReservaDAO reservaDAO = new ReservaDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        Usuario usuario = obtenerUsuarioAutenticado(
                request,
                response
        );

        if (usuario == null) {
            return;
        }

        request.setAttribute(
                "title",
                "DOMINIC - Mis Reservas"
        );

        request.setAttribute(
                "page",
                "misReservas"
        );

        request.setAttribute(
                "listaReservas",
                reservaDAO.listarPorUsuario(
                        usuario.getIdUsuario()
                )
        );

        request.getRequestDispatcher(
                "/misReservas.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Usuario usuario = obtenerUsuarioAutenticado(
                request,
                response
        );

        if (usuario == null) {
            return;
        }

        String accion = request.getParameter("accion");

        if (!"cancelar".equals(accion)) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/misReservas?error=accion"
            );

            return;
        }

        String idReservaTexto =
                request.getParameter("idReserva");

        int idReserva;

        try {
            idReserva = Integer.parseInt(idReservaTexto);

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/misReservas?error=id"
            );

            return;
        }

        boolean cancelada =
                reservaDAO.cancelarPorUsuario(
                        idReserva,
                        usuario.getIdUsuario()
                );

        if (!cancelada) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/misReservas?error=cancelacion"
            );

            return;
        }

        response.sendRedirect(
                request.getContextPath()
                + "/misReservas?ok=cancelada"
        );
    }

    private Usuario obtenerUsuarioAutenticado(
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

            return null;
        }

        return (Usuario) session.getAttribute(
                "usuarioLogueado"
        );
    }
}