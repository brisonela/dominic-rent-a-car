package com.prueba.dom.controller;

import com.prueba.dom.dao.VehiculoDAO;
import com.prueba.dom.model.Usuario;
import com.prueba.dom.model.Vehiculo;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Year;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(
        name = "VehiculoPropietarioServlet",
        urlPatterns = {"/vehiculoPropietario"}
)
public class VehiculoPropietarioServlet extends HttpServlet {

    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        if (!verificarAcceso(request, response)) {
            return;
        }

        String accion = request.getParameter("accion");

        if (accion == null || accion.trim().isEmpty()) {
            response.sendRedirect(
                    request.getContextPath() + "/propietario"
            );
            return;
        }

        switch (accion) {
            case "nuevo":
                mostrarFormularioNuevo(request, response);
                break;

            case "editar":
                mostrarFormularioEditar(request, response);
                break;

            default:
                response.sendRedirect(
                        request.getContextPath() + "/propietario"
                );
                break;
        }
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

        String accion = request.getParameter("accion");

        if (accion == null || accion.trim().isEmpty()) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=accionVehiculo"
            );
            return;
        }

        switch (accion) {
            case "crear":
                crearVehiculo(request, response);
                break;

            case "actualizar":
                actualizarVehiculo(request, response);
                break;

            case "desactivar":
                desactivarVehiculo(request, response);
                break;

            default:
                response.sendRedirect(
                        request.getContextPath()
                        + "/propietario?error=accionVehiculo"
                );
                break;
        }
    }

    private void mostrarFormularioNuevo(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setAttribute(
                "title",
                "DOMINIC - Registrar vehículo"
        );

        request.setAttribute("modo", "nuevo");

        request.getRequestDispatcher(
                "/formVehiculo.jsp"
        ).forward(request, response);
    }

    private void mostrarFormularioEditar(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        String idVehiculoTexto =
                request.getParameter("idVehiculo");

        int idVehiculo;

        try {
            idVehiculo = Integer.parseInt(idVehiculoTexto);
        } catch (NumberFormatException e) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=idVehiculo"
            );
            return;
        }

        Usuario usuario = obtenerUsuario(request);

        Vehiculo vehiculo =
                vehiculoDAO.buscarPorIdYPropietario(
                        idVehiculo,
                        usuario.getIdUsuario()
                );

        if (vehiculo == null) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=vehiculoNoEncontrado"
            );
            return;
        }

        request.setAttribute(
                "title",
                "DOMINIC - Editar vehículo"
        );

        request.setAttribute("modo", "editar");
        request.setAttribute("vehiculo", vehiculo);

        request.getRequestDispatcher(
                "/formVehiculo.jsp"
        ).forward(request, response);
    }

    private void crearVehiculo(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        Usuario usuario = obtenerUsuario(request);

        Vehiculo vehiculo = construirVehiculoDesdeFormulario(
                request,
                response,
                false
        );

        if (vehiculo == null) {
            return;
        }

        String placa = vehiculo.getPlaca();

        if (vehiculoDAO.existePlaca(placa)) {
            mostrarFormularioConError(
                    request,
                    response,
                    vehiculo,
                    "Ya existe un vehículo registrado con esa placa.",
                    "nuevo"
            );
            return;
        }

        boolean registrado =
                vehiculoDAO.insertar(
                        vehiculo,
                        usuario.getIdUsuario()
                );

        if (!registrado) {
            mostrarFormularioConError(
                    request,
                    response,
                    vehiculo,
                    "No se pudo registrar el vehículo.",
                    "nuevo"
            );
            return;
        }

        response.sendRedirect(
                request.getContextPath()
                + "/propietario?ok=vehiculoCreado"
        );
    }

    private void actualizarVehiculo(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        Usuario usuario = obtenerUsuario(request);

        String idVehiculoTexto =
                request.getParameter("idVehiculo");

        int idVehiculo;

        try {
            idVehiculo = Integer.parseInt(idVehiculoTexto);
        } catch (NumberFormatException e) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=idVehiculo"
            );
            return;
        }

        Vehiculo existente =
                vehiculoDAO.buscarPorIdYPropietario(
                        idVehiculo,
                        usuario.getIdUsuario()
                );

        if (existente == null) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=vehiculoNoEncontrado"
            );
            return;
        }

        Vehiculo vehiculo = construirVehiculoDesdeFormulario(
                request,
                response,
                true
        );

        if (vehiculo == null) {
            return;
        }

        vehiculo.setIdVehiculo(idVehiculo);

        if (vehiculoDAO.existePlacaEnOtroVehiculo(
                vehiculo.getPlaca(),
                idVehiculo
        )) {
            mostrarFormularioConError(
                    request,
                    response,
                    vehiculo,
                    "La placa pertenece a otro vehículo.",
                    "editar"
            );
            return;
        }

        boolean actualizado =
                vehiculoDAO.actualizar(
                        vehiculo,
                        usuario.getIdUsuario()
                );

        if (!actualizado) {
            mostrarFormularioConError(
                    request,
                    response,
                    vehiculo,
                    "No se pudo actualizar el vehículo.",
                    "editar"
            );
            return;
        }

        response.sendRedirect(
                request.getContextPath()
                + "/propietario?ok=vehiculoActualizado"
        );
    }

    private void desactivarVehiculo(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        Usuario usuario = obtenerUsuario(request);

        String idVehiculoTexto =
                request.getParameter("idVehiculo");

        int idVehiculo;

        try {
            idVehiculo = Integer.parseInt(idVehiculoTexto);
        } catch (NumberFormatException e) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=idVehiculo"
            );
            return;
        }

        boolean desactivado =
                vehiculoDAO.desactivar(
                        idVehiculo,
                        usuario.getIdUsuario()
                );

        if (!desactivado) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/propietario?error=desactivarVehiculo"
            );
            return;
        }

        response.sendRedirect(
                request.getContextPath()
                + "/propietario?ok=vehiculoDesactivado"
        );
    }

    private Vehiculo construirVehiculoDesdeFormulario(
            HttpServletRequest request,
            HttpServletResponse response,
            boolean esEdicion
    ) throws ServletException, IOException {

        String idCategoriaTexto =
                request.getParameter("idCategoria");

        String nombre =
                limpiar(request.getParameter("nombre"));

        String marca =
                limpiar(request.getParameter("marca"));

        String modelo =
                limpiar(request.getParameter("modelo"));

        String anioTexto =
                request.getParameter("anio");

        String precioTexto =
                request.getParameter("precioDia");

        String descripcion =
                limpiar(request.getParameter("descripcion"));

        String placa =
                limpiar(request.getParameter("placa"))
                        .toUpperCase();

        String imagen =
                limpiar(request.getParameter("imagen"));

        String estado =
                limpiar(request.getParameter("estado"));

        if (nombre.isEmpty()
                || marca.isEmpty()
                || modelo.isEmpty()
                || placa.isEmpty()
                || idCategoriaTexto == null
                || anioTexto == null
                || precioTexto == null
                || estado.isEmpty()) {

            mostrarFormularioConError(
                    request,
                    response,
                    null,
                    "Completa todos los campos obligatorios.",
                    esEdicion ? "editar" : "nuevo"
            );

            return null;
        }

        int idCategoria;
        int anio;
        BigDecimal precioDia;

        try {
            idCategoria = Integer.parseInt(idCategoriaTexto);
            anio = Integer.parseInt(anioTexto);
            precioDia = new BigDecimal(precioTexto);

        } catch (NumberFormatException e) {

            mostrarFormularioConError(
                    request,
                    response,
                    null,
                    "El año, la categoría o el precio no son válidos.",
                    esEdicion ? "editar" : "nuevo"
            );

            return null;
        }

        if (idCategoria < 1 || idCategoria > 3) {
            mostrarFormularioConError(
                    request,
                    response,
                    null,
                    "La categoría seleccionada no es válida.",
                    esEdicion ? "editar" : "nuevo"
            );
            return null;
        }

        int anioActual = Year.now().getValue();

        if (anio < 1980 || anio > anioActual + 1) {
            mostrarFormularioConError(
                    request,
                    response,
                    null,
                    "El año del vehículo no es válido.",
                    esEdicion ? "editar" : "nuevo"
            );
            return null;
        }

        if (precioDia.compareTo(BigDecimal.ZERO) <= 0) {
            mostrarFormularioConError(
                    request,
                    response,
                    null,
                    "El precio por día debe ser mayor que cero.",
                    esEdicion ? "editar" : "nuevo"
            );
            return null;
        }

        if (!placa.matches("[A-Z0-9-]{5,20}")) {
            mostrarFormularioConError(
                    request,
                    response,
                    null,
                    "La placa solo puede contener letras, números y guiones.",
                    esEdicion ? "editar" : "nuevo"
            );
            return null;
        }

        if (!estado.equals("Disponible")
                && !estado.equals("Mantenimiento")
                && !estado.equals("Inactivo")) {

            mostrarFormularioConError(
                    request,
                    response,
                    null,
                    "El estado seleccionado no es válido.",
                    esEdicion ? "editar" : "nuevo"
            );
            return null;
        }

        if (imagen.isEmpty()) {
            imagen = "img/auto1.jpg";
        }

        Vehiculo vehiculo = new Vehiculo();

        vehiculo.setIdCategoria(idCategoria);
        vehiculo.setNombre(nombre);
        vehiculo.setMarca(marca);
        vehiculo.setModelo(modelo);
        vehiculo.setAnio(anio);
        vehiculo.setPrecioDia(precioDia);
        vehiculo.setDescripcion(descripcion);
        vehiculo.setPlaca(placa);
        vehiculo.setImagen(imagen);
        vehiculo.setEstado(estado);

        return vehiculo;
    }

    private void mostrarFormularioConError(
            HttpServletRequest request,
            HttpServletResponse response,
            Vehiculo vehiculo,
            String error,
            String modo
    ) throws ServletException, IOException {

        request.setAttribute(
                "title",
                "DOMINIC - Vehículo"
        );

        request.setAttribute("error", error);
        request.setAttribute("modo", modo);

        if (vehiculo != null) {
            request.setAttribute("vehiculo", vehiculo);
        }

        request.getRequestDispatcher(
                "/formVehiculo.jsp"
        ).forward(request, response);
    }

    private Usuario obtenerUsuario(
            HttpServletRequest request
    ) {

        HttpSession session =
                request.getSession(false);

        return (Usuario) session.getAttribute(
                "usuarioLogueado"
        );
    }

    private String limpiar(String valor) {

        if (valor == null) {
            return "";
        }

        return valor.trim();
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

        if (rol != 2) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/home"
            );

            return false;
        }

        return true;
    }
}