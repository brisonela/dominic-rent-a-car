package com.prueba.dom.controller;

import com.prueba.dom.dao.UsuarioDAO;
import com.prueba.dom.model.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    private final UsuarioDAO dao = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        Usuario usuario = dao.buscarPorCorreo(correo);

        if (usuario == null || !usuario.getPassword().equals(UsuarioDAO.hash(password))) {
            request.setAttribute("error", "Correo o contraseña incorrectos.");
            request.setAttribute("title", "DOM - Login");
            request.setAttribute("page", "login");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        if (!"activo".equals(usuario.getEstado())) {
            request.setAttribute("error", "Tu cuenta está inactiva. Contacta al administrador.");
            request.setAttribute("title", "DOM - Login");
            request.setAttribute("page", "login");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("usuarioLogueado", usuario);
        session.setAttribute("rolUsuario", usuario.getIdRol());
        response.sendRedirect("home");
    }
}
