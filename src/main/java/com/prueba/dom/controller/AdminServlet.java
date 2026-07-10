package com.prueba.dom.controller;

import com.prueba.dom.dao.ReservaDAO;
import com.prueba.dom.dao.UsuarioDAO;
import com.prueba.dom.dao.VehiculoDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "AdminServlet", urlPatterns = {"/admin"})
public class AdminServlet extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final ReservaDAO reservaDAO = new ReservaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        if ((int) session.getAttribute("rolUsuario") != 3) {
            response.sendRedirect("home");
            return;
        }
        request.setAttribute("title", "DOM - Panel Admin");
        request.setAttribute("page", "admin");
        request.setAttribute("listaUsuarios", usuarioDAO.listar());
        request.setAttribute("listaVehiculos", vehiculoDAO.listarTodos());
        request.setAttribute("listaReservas", reservaDAO.listarTodas());
        request.getRequestDispatcher("/panelAdmin.jsp").forward(request, response);
    }
}
