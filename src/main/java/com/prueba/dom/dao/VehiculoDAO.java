package com.prueba.dom.dao;

import com.prueba.dom.config.ConexionBD;
import com.prueba.dom.model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    public List<Vehiculo> obtenerVehiculos() {
        List<Vehiculo> lista = new ArrayList<>();

        String sql
                = "SELECT id_vehiculo, id_categoria, id_propietario, nombre, "
                + "marca, modelo, anio, precio_dia, descripcion, imagen, placa, "
                + "estado, fecha_creacion, fecha_actualizacion "
                + "FROM vehiculo "
                + "WHERE estado = 'Disponible' "
                + "ORDER BY id_vehiculo";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearVehiculo(rs));
            }
        } catch (SQLException e) {
            System.err.println(
                    "Error al obtener vehículos disponibles: " + e.getMessage()
            );
            e.printStackTrace();
        }

        return lista;
    }

    public List<Vehiculo> listarTodos() {
        List<Vehiculo> lista = new ArrayList<>();

        String sql
                = "SELECT id_vehiculo, id_categoria, id_propietario, nombre, "
                + "marca, modelo, anio, precio_dia, descripcion, imagen, placa, "
                + "estado, fecha_creacion, fecha_actualizacion "
                + "FROM vehiculo "
                + "ORDER BY id_vehiculo";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearVehiculo(rs));
            }
        } catch (SQLException e) {
            System.err.println(
                    "Error al listar todos los vehículos: " + e.getMessage()
            );
            e.printStackTrace();
        }

        return lista;
    }

    public List<Vehiculo> listarPorPropietario(int idPropietario) {
        List<Vehiculo> lista = new ArrayList<>();

        String sql
                = "SELECT id_vehiculo, id_categoria, id_propietario, nombre, "
                + "marca, modelo, anio, precio_dia, descripcion, imagen, placa, "
                + "estado, fecha_creacion, fecha_actualizacion "
                + "FROM vehiculo "
                + "WHERE id_propietario = ? "
                + "ORDER BY id_vehiculo";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPropietario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearVehiculo(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println(
                    "Error al listar vehículos por propietario: " + e.getMessage()
            );
            e.printStackTrace();
        }

        return lista;
    }

    public Vehiculo buscarPorId(int idVehiculo) {
        String sql
                = "SELECT id_vehiculo, id_categoria, id_propietario, nombre, "
                + "marca, modelo, anio, precio_dia, descripcion, imagen, placa, "
                + "estado, fecha_creacion, fecha_actualizacion "
                + "FROM vehiculo "
                + "WHERE id_vehiculo = ?";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idVehiculo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearVehiculo(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println(
                    "Error al buscar vehículo por ID: " + e.getMessage()
            );
            e.printStackTrace();
        }

        return null;
    }

    private Vehiculo mapearVehiculo(ResultSet rs) throws SQLException {
        Vehiculo vehiculo = new Vehiculo();

        vehiculo.setIdVehiculo(rs.getInt("id_vehiculo"));
        vehiculo.setIdCategoria(rs.getInt("id_categoria"));
        vehiculo.setIdPropietario(rs.getInt("id_propietario"));

        vehiculo.setNombre(rs.getString("nombre"));
        vehiculo.setMarca(rs.getString("marca"));
        vehiculo.setModelo(rs.getString("modelo"));
        vehiculo.setAnio(rs.getInt("anio"));
        vehiculo.setPrecioDia(rs.getBigDecimal("precio_dia"));

        vehiculo.setDescripcion(rs.getString("descripcion"));
        vehiculo.setImagen(rs.getString("imagen"));
        vehiculo.setPlaca(rs.getString("placa"));
        vehiculo.setEstado(rs.getString("estado"));

        Timestamp fechaCreacion = rs.getTimestamp("fecha_creacion");

        if (fechaCreacion != null) {
            vehiculo.setFechaCreacion(fechaCreacion.toLocalDateTime());
        }

        Timestamp fechaActualizacion = rs.getTimestamp("fecha_actualizacion");

        if (fechaActualizacion != null) {
            vehiculo.setFechaActualizacion(
                    fechaActualizacion.toLocalDateTime()
            );
        }

        return vehiculo;
    }

    public boolean insertar(
            Vehiculo vehiculo,
            int idPropietario
    ) {

        String sql
                = "INSERT INTO vehiculo ("
                + "id_categoria, id_propietario, nombre, marca, modelo, "
                + "anio, precio_dia, descripcion, placa, imagen, estado"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vehiculo.getIdCategoria());
            ps.setInt(2, idPropietario);
            ps.setString(3, vehiculo.getNombre());
            ps.setString(4, vehiculo.getMarca());
            ps.setString(5, vehiculo.getModelo());
            ps.setInt(6, vehiculo.getAnio());
            ps.setBigDecimal(7, vehiculo.getPrecioDia());
            ps.setString(8, vehiculo.getDescripcion());
            ps.setString(9, vehiculo.getPlaca());
            ps.setString(10, vehiculo.getImagen());
            ps.setString(11, vehiculo.getEstado());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            System.err.println(
                    "Error al registrar vehículo: "
                    + e.getMessage()
            );

            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(
            Vehiculo vehiculo,
            int idPropietario
    ) {

        String sql
                = "UPDATE vehiculo SET "
                + "id_categoria = ?, "
                + "nombre = ?, "
                + "marca = ?, "
                + "modelo = ?, "
                + "anio = ?, "
                + "precio_dia = ?, "
                + "descripcion = ?, "
                + "placa = ?, "
                + "imagen = ?, "
                + "estado = ? "
                + "WHERE id_vehiculo = ? "
                + "AND id_propietario = ?";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vehiculo.getIdCategoria());
            ps.setString(2, vehiculo.getNombre());
            ps.setString(3, vehiculo.getMarca());
            ps.setString(4, vehiculo.getModelo());
            ps.setInt(5, vehiculo.getAnio());
            ps.setBigDecimal(6, vehiculo.getPrecioDia());
            ps.setString(7, vehiculo.getDescripcion());
            ps.setString(8, vehiculo.getPlaca());
            ps.setString(9, vehiculo.getImagen());
            ps.setString(10, vehiculo.getEstado());
            ps.setInt(11, vehiculo.getIdVehiculo());
            ps.setInt(12, idPropietario);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            System.err.println(
                    "Error al actualizar vehículo: "
                    + e.getMessage()
            );

            e.printStackTrace();
            return false;
        }
    }

    public Vehiculo buscarPorIdYPropietario(
            int idVehiculo,
            int idPropietario
    ) {

        String sql
                = "SELECT id_vehiculo, id_categoria, id_propietario, nombre, "
                + "marca, modelo, anio, precio_dia, descripcion, imagen, placa, "
                + "estado, fecha_creacion, fecha_actualizacion "
                + "FROM vehiculo "
                + "WHERE id_vehiculo = ? "
                + "AND id_propietario = ?";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idVehiculo);
            ps.setInt(2, idPropietario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapearVehiculo(rs);
                }
            }

        } catch (SQLException e) {

            System.err.println(
                    "Error al buscar vehículo del propietario: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }

        return null;
    }

    public boolean desactivar(
            int idVehiculo,
            int idPropietario
    ) {

        String sql
                = "UPDATE vehiculo "
                + "SET estado = 'Inactivo' "
                + "WHERE id_vehiculo = ? "
                + "AND id_propietario = ?";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idVehiculo);
            ps.setInt(2, idPropietario);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            System.err.println(
                    "Error al desactivar vehículo: "
                    + e.getMessage()
            );

            e.printStackTrace();
            return false;
        }
    }

    public boolean existePlaca(String placa) {

        String sql
                = "SELECT COUNT(*) AS cantidad "
                + "FROM vehiculo "
                + "WHERE UPPER(placa) = UPPER(?)";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, placa);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("cantidad") > 0;
                }
            }

        } catch (SQLException e) {

            System.err.println(
                    "Error al verificar la placa: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }

        return true;
    }

    public boolean existePlacaEnOtroVehiculo(
            String placa,
            int idVehiculo
    ) {

        String sql
                = "SELECT COUNT(*) AS cantidad "
                + "FROM vehiculo "
                + "WHERE UPPER(placa) = UPPER(?) "
                + "AND id_vehiculo <> ?";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, placa);
            ps.setInt(2, idVehiculo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("cantidad") > 0;
                }
            }

        } catch (SQLException e) {

            System.err.println(
                    "Error al verificar placa durante edición: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }

        return true;
    }
}
