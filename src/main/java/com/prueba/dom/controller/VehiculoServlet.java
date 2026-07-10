package com.prueba.dom.controller;

import com.prueba.dom.dao.VehiculoDAO;
import com.prueba.dom.model.Vehiculo;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "VehiculoServlet", urlPatterns = {"/vehiculos"})
public class VehiculoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        VehiculoDAO vehiculoDAO = new VehiculoDAO();
        List<Vehiculo> listaVehiculos = vehiculoDAO.obtenerVehiculos();

        request.setAttribute("title", "DOMINIC - Vehículos");
        request.setAttribute("page", "vehiculos");
        request.setAttribute("listaVehiculos", listaVehiculos);

        request.getRequestDispatcher("/vehiculos.jsp").forward(request, response);
    }
}