package com.prueba.dom.controller;

import com.prueba.dom.dao.UsuarioDAO;
import com.prueba.dom.model.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "RegistroServlet", urlPatterns = {"/registro"})
public class RegistroServlet extends HttpServlet {

    private final UsuarioDAO dao = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String nombres = request.getParameter("nombres");
        String apellidos = request.getParameter("apellidos");
        String correo = request.getParameter("correo");
        String password = request.getParameter("password");
        String confirmarPassword = request.getParameter("confirmarPassword");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");

        request.setAttribute("title", "DOM - Confirmación de Registro");
        request.setAttribute("page", "registro");

        if (!password.equals(confirmarPassword)) {
            request.setAttribute("error", "Las contraseñas no coinciden.");
            reponerCampos(request, nombres, apellidos, correo, telefono, direccion);
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        Usuario u = new Usuario(nombres, apellidos, correo, UsuarioDAO.hash(password), telefono, direccion, 1);

        if (!dao.insertar(u)) {
            request.setAttribute("error", "El correo ya está registrado. Usa otro o inicia sesión.");
            reponerCampos(request, nombres, apellidos, correo, telefono, direccion);
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        reponerCampos(request, nombres, apellidos, correo, telefono, direccion);
        request.getRequestDispatcher("/registroResultado.jsp").forward(request, response);
    }

    private void reponerCampos(HttpServletRequest req, String nombres, String apellidos,
                                String correo, String telefono, String direccion) {
        req.setAttribute("nombres", nombres);
        req.setAttribute("apellidos", apellidos);
        req.setAttribute("correo", correo);
        req.setAttribute("telefono", telefono);
        req.setAttribute("direccion", direccion);
    }
}
