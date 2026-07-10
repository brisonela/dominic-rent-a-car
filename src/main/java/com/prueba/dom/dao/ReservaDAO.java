package com.prueba.dom.dao;

import com.prueba.dom.config.ConexionBD;
import com.prueba.dom.model.Reserva;
import com.prueba.dom.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReservaDAO {

    private static final Set<String> ESTADOS_PERMITIDOS
            = new HashSet<>(Arrays.asList(
                    "Aceptada",
                    "Rechazada",
                    "Cancelada",
                    "Finalizada"
            ));

    /**
     * Registra una reserva solamente si el vehículo continúa disponible y no
     * tiene reservas superpuestas.
     */
    public boolean insertar(Reserva reserva) {

        String bloquearVehiculo
                = "SELECT id_vehiculo "
                + "FROM vehiculo "
                + "WHERE id_vehiculo = ? "
                + "AND LOWER(estado) = 'disponible' "
                + "FOR UPDATE";

        String verificarCruce
                = "SELECT COUNT(*) AS cantidad "
                + "FROM reserva "
                + "WHERE id_vehiculo = ? "
                + "AND LOWER(estado_reserva) IN ('pendiente', 'aceptada') "
                + "AND fecha_inicio <= ? "
                + "AND fecha_fin >= ?";

        String insertarReserva
                = "INSERT INTO reserva ("
                + "id_usuario, id_vehiculo, fecha_inicio, fecha_fin, "
                + "mensaje, estado_reserva"
                + ") VALUES (?, ?, ?, ?, ?, 'Pendiente')";

        Connection conn = null;

        try {
            conn = ConexionBD.getConnection();
            conn.setAutoCommit(false);

            /*
             * Se bloquea temporalmente el vehículo para evitar que dos
             * solicitudes simultáneas reserven las mismas fechas.
             */
            try (PreparedStatement ps
                    = conn.prepareStatement(bloquearVehiculo)) {

                ps.setInt(1, reserva.getIdVehiculo());

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }
                }
            }

            Date fechaInicio
                    = Date.valueOf(reserva.getFechaInicio());

            Date fechaFin
                    = Date.valueOf(reserva.getFechaFin());

            try (PreparedStatement ps
                    = conn.prepareStatement(verificarCruce)) {

                ps.setInt(1, reserva.getIdVehiculo());
                ps.setDate(2, fechaFin);
                ps.setDate(3, fechaInicio);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()
                            && rs.getInt("cantidad") > 0) {

                        conn.rollback();
                        return false;
                    }
                }
            }

            try (PreparedStatement ps
                    = conn.prepareStatement(insertarReserva)) {

                ps.setInt(1, reserva.getIdUsuario());
                ps.setInt(2, reserva.getIdVehiculo());
                ps.setDate(3, fechaInicio);
                ps.setDate(4, fechaFin);
                ps.setString(5, reserva.getMensaje());

                int filasInsertadas = ps.executeUpdate();

                if (filasInsertadas != 1) {
                    conn.rollback();
                    return false;
                }
            }

            conn.commit();
            return true;

        } catch (SQLException | IllegalArgumentException e) {

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            System.err.println(
                    "Error al registrar la reserva: "
                    + e.getMessage()
            );

            e.printStackTrace();
            return false;

        } finally {

            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Permite consultar disponibilidad antes de intentar registrar. La
     * verificación definitiva vuelve a realizarse dentro de insertar().
     */
    public boolean verificarDisponibilidad(
            int idVehiculo,
            String fechaInicioTexto,
            String fechaFinTexto
    ) {

        String sql
                = "SELECT COUNT(*) AS cantidad "
                + "FROM reserva "
                + "WHERE id_vehiculo = ? "
                + "AND LOWER(estado_reserva) IN ('pendiente', 'aceptada') "
                + "AND fecha_inicio <= ? "
                + "AND fecha_fin >= ?";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            Date fechaInicio
                    = Date.valueOf(fechaInicioTexto);

            Date fechaFin
                    = Date.valueOf(fechaFinTexto);

            ps.setInt(1, idVehiculo);
            ps.setDate(2, fechaFin);
            ps.setDate(3, fechaInicio);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("cantidad") == 0;
                }
            }

        } catch (SQLException | IllegalArgumentException e) {

            System.err.println(
                    "Error al verificar disponibilidad: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }

        return false;
    }

    public List<Reserva> listarPorUsuario(int idUsuario) {

        List<Reserva> lista = new ArrayList<>();

        String sql
                = "SELECT "
                + "r.id_reserva, "
                + "r.id_vehiculo, "
                + "r.fecha_inicio, "
                + "r.fecha_fin, "
                + "r.mensaje, "
                + "r.estado_reserva, "
                + "r.fecha_registro, "
                + "v.nombre AS nombreVehiculo "
                + "FROM reserva r "
                + "INNER JOIN vehiculo v "
                + "ON r.id_vehiculo = v.id_vehiculo "
                + "WHERE r.id_usuario = ? "
                + "ORDER BY r.fecha_registro DESC";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Reserva reserva = new Reserva();

                    reserva.setIdReserva(
                            rs.getInt("id_reserva")
                    );

                    reserva.setIdVehiculo(
                            rs.getInt("id_vehiculo")
                    );

                    reserva.setFechaInicio(
                            rs.getString("fecha_inicio")
                    );

                    reserva.setFechaFin(
                            rs.getString("fecha_fin")
                    );

                    reserva.setMensaje(
                            rs.getString("mensaje")
                    );

                    reserva.setEstadoReserva(
                            rs.getString("estado_reserva")
                    );

                    reserva.setFechaRegistro(
                            rs.getString("fecha_registro")
                    );

                    reserva.setNombreVehiculo(
                            rs.getString("nombreVehiculo")
                    );

                    lista.add(reserva);
                }
            }

        } catch (SQLException e) {

            System.err.println(
                    "Error al listar reservas del usuario: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }

        return lista;
    }

    public List<Reserva> listarTodas() {

        List<Reserva> lista = new ArrayList<>();

        String sql
                = "SELECT "
                + "r.id_reserva, "
                + "r.id_usuario, "
                + "r.id_vehiculo, "
                + "r.fecha_inicio, "
                + "r.fecha_fin, "
                + "r.mensaje, "
                + "r.estado_reserva, "
                + "r.fecha_registro, "
                + "v.nombre AS nombreVehiculo, "
                + "u.nombres AS nombresUsuario, "
                + "u.apellidos AS apellidosUsuario "
                + "FROM reserva r "
                + "INNER JOIN vehiculo v "
                + "ON r.id_vehiculo = v.id_vehiculo "
                + "INNER JOIN usuario u "
                + "ON r.id_usuario = u.id_usuario "
                + "ORDER BY r.fecha_registro DESC";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Reserva reserva = mapearReservaCompleta(rs);
                lista.add(reserva);
            }

        } catch (SQLException e) {

            System.err.println(
                    "Error al listar todas las reservas: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }

        return lista;
    }

    /**
     * Lista únicamente reservas correspondientes a vehículos pertenecientes al
     * propietario indicado.
     */
    public List<Reserva> listarPorPropietario(
            int idPropietario
    ) {

        List<Reserva> lista = new ArrayList<>();

        String sql
                = "SELECT "
                + "r.id_reserva, "
                + "r.id_usuario, "
                + "r.id_vehiculo, "
                + "r.fecha_inicio, "
                + "r.fecha_fin, "
                + "r.mensaje, "
                + "r.estado_reserva, "
                + "r.fecha_registro, "
                + "v.nombre AS nombreVehiculo, "
                + "u.nombres AS nombresUsuario, "
                + "u.apellidos AS apellidosUsuario "
                + "FROM reserva r "
                + "INNER JOIN vehiculo v "
                + "ON r.id_vehiculo = v.id_vehiculo "
                + "INNER JOIN usuario u "
                + "ON r.id_usuario = u.id_usuario "
                + "WHERE v.id_propietario = ? "
                + "ORDER BY r.fecha_registro DESC";

        try (
                Connection conn = ConexionBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPropietario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Reserva reserva
                            = mapearReservaCompleta(rs);

                    lista.add(reserva);
                }
            }

        } catch (SQLException e) {

            System.err.println(
                    "Error al listar reservas del propietario: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }

        return lista;
    }

    /**
     * Actualiza el estado y registra el historial dentro de una sola
     * transacción.
     */
    public boolean actualizarEstado(
            int idReserva,
            String estadoNuevo
    ) {

        if (estadoNuevo == null
                || !ESTADOS_PERMITIDOS.contains(
                        estadoNuevo
                )) {

            return false;
        }

        String consultarEstado
                = "SELECT estado_reserva "
                + "FROM reserva "
                + "WHERE id_reserva = ? "
                + "FOR UPDATE";

        String actualizar
                = "UPDATE reserva "
                + "SET estado_reserva = ? "
                + "WHERE id_reserva = ?";

        String insertarHistorial
                = "INSERT INTO historial_reservas ("
                + "id_reserva, estado_anterior, "
                + "estado_nuevo, observacion"
                + ") VALUES (?, ?, ?, ?)";

        Connection conn = null;

        try {
            conn = ConexionBD.getConnection();
            conn.setAutoCommit(false);

            String estadoAnterior;

            try (PreparedStatement ps
                    = conn.prepareStatement(
                            consultarEstado
                    )) {

                        ps.setInt(1, idReserva);

                        try (ResultSet rs = ps.executeQuery()) {

                            if (!rs.next()) {
                                conn.rollback();
                                return false;
                            }

                            estadoAnterior
                                    = rs.getString(
                                            "estado_reserva"
                                    );
                        }
                    }

                    if (!"Pendiente".equalsIgnoreCase(
                            estadoAnterior
                    )) {

                        conn.rollback();
                        return false;
                    }

                    try (PreparedStatement ps
                            = conn.prepareStatement(actualizar)) {

                        ps.setString(1, estadoNuevo);
                        ps.setInt(2, idReserva);

                        if (ps.executeUpdate() != 1) {
                            conn.rollback();
                            return false;
                        }
                    }

                    try (PreparedStatement ps
                            = conn.prepareStatement(
                                    insertarHistorial
                            )) {

                                ps.setInt(1, idReserva);
                                ps.setString(2, estadoAnterior);
                                ps.setString(3, estadoNuevo);
                                ps.setString(
                                        4,
                                        "Cambio de estado de reserva"
                                );

                                if (ps.executeUpdate() != 1) {
                                    conn.rollback();
                                    return false;
                                }
                            }

                            conn.commit();
                            return true;

        } catch (SQLException e) {

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            System.err.println(
                    "Error al actualizar el estado: "
                    + e.getMessage()
            );

            e.printStackTrace();
            return false;

        } finally {

            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private Reserva mapearReservaCompleta(
            ResultSet rs
    ) throws SQLException {

        Reserva reserva = new Reserva();

        reserva.setIdReserva(
                rs.getInt("id_reserva")
        );

        reserva.setIdUsuario(
                rs.getInt("id_usuario")
        );

        reserva.setIdVehiculo(
                rs.getInt("id_vehiculo")
        );

        reserva.setFechaInicio(
                rs.getString("fecha_inicio")
        );

        reserva.setFechaFin(
                rs.getString("fecha_fin")
        );

        reserva.setMensaje(
                rs.getString("mensaje")
        );

        reserva.setEstadoReserva(
                rs.getString("estado_reserva")
        );

        reserva.setFechaRegistro(
                rs.getString("fecha_registro")
        );

        reserva.setNombreVehiculo(
                rs.getString("nombreVehiculo")
        );

        reserva.setNombresUsuario(
                rs.getString("nombresUsuario")
        );

        reserva.setApellidosUsuario(
                rs.getString("apellidosUsuario")
        );

        return reserva;
    }

    public boolean actualizarEstadoPorPropietario(
            int idReserva,
            int idPropietario,
            String estadoNuevo
    ) {

        if (estadoNuevo == null
                || !ESTADOS_PERMITIDOS.contains(estadoNuevo)) {
            return false;
        }

        String consultar
                = "SELECT r.estado_reserva "
                + "FROM reserva r "
                + "INNER JOIN vehiculo v "
                + "ON r.id_vehiculo = v.id_vehiculo "
                + "WHERE r.id_reserva = ? "
                + "AND v.id_propietario = ? "
                + "FOR UPDATE";

        String actualizar
                = "UPDATE reserva r "
                + "INNER JOIN vehiculo v "
                + "ON r.id_vehiculo = v.id_vehiculo "
                + "SET r.estado_reserva = ? "
                + "WHERE r.id_reserva = ? "
                + "AND v.id_propietario = ?";

        String historial
                = "INSERT INTO historial_reservas ("
                + "id_reserva, estado_anterior, estado_nuevo, observacion"
                + ") VALUES (?, ?, ?, ?)";

        Connection conn = null;

        try {
            conn = ConexionBD.getConnection();
            conn.setAutoCommit(false);

            String estadoAnterior;

            try (PreparedStatement ps = conn.prepareStatement(consultar)) {

                ps.setInt(1, idReserva);
                ps.setInt(2, idPropietario);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }

                    estadoAnterior = rs.getString("estado_reserva");
                }
            }

            if (!"Pendiente".equalsIgnoreCase(estadoAnterior)) {
                conn.rollback();
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(actualizar)) {

                ps.setString(1, estadoNuevo);
                ps.setInt(2, idReserva);
                ps.setInt(3, idPropietario);

                if (ps.executeUpdate() != 1) {
                    conn.rollback();
                    return false;
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(historial)) {

                ps.setInt(1, idReserva);
                ps.setString(2, estadoAnterior);
                ps.setString(3, estadoNuevo);
                ps.setString(
                        4,
                        "Cambio realizado por el propietario del vehículo"
                );

                if (ps.executeUpdate() != 1) {
                    conn.rollback();
                    return false;
                }
            }

            conn.commit();
            return true;

        } catch (SQLException e) {

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            System.err.println(
                    "Error al actualizar reserva del propietario: "
                    + e.getMessage()
            );

            e.printStackTrace();
            return false;

        } finally {

            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public boolean cancelarPorUsuario(
            int idReserva,
            int idUsuario
    ) {

        String consultar
                = "SELECT estado_reserva, fecha_inicio "
                + "FROM reserva "
                + "WHERE id_reserva = ? "
                + "AND id_usuario = ? "
                + "FOR UPDATE";

        String actualizar
                = "UPDATE reserva "
                + "SET estado_reserva = 'Cancelada' "
                + "WHERE id_reserva = ? "
                + "AND id_usuario = ?";

        String historial
                = "INSERT INTO historial_reservas ("
                + "id_reserva, estado_anterior, estado_nuevo, observacion"
                + ") VALUES (?, ?, 'Cancelada', ?)";

        Connection conn = null;

        try {
            conn = ConexionBD.getConnection();
            conn.setAutoCommit(false);

            String estadoAnterior;
            Date fechaInicio;

            try (PreparedStatement ps
                    = conn.prepareStatement(consultar)) {

                ps.setInt(1, idReserva);
                ps.setInt(2, idUsuario);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }

                    estadoAnterior
                            = rs.getString("estado_reserva");

                    fechaInicio
                            = rs.getDate("fecha_inicio");
                }
            }

            boolean estadoCancelable
                    = "Pendiente".equalsIgnoreCase(estadoAnterior)
                    || "Aceptada".equalsIgnoreCase(estadoAnterior);

            if (!estadoCancelable) {
                conn.rollback();
                return false;
            }

            Date fechaActual
                    = Date.valueOf(java.time.LocalDate.now());

            if (fechaInicio.before(fechaActual)) {
                conn.rollback();
                return false;
            }

            try (PreparedStatement ps
                    = conn.prepareStatement(actualizar)) {

                ps.setInt(1, idReserva);
                ps.setInt(2, idUsuario);

                if (ps.executeUpdate() != 1) {
                    conn.rollback();
                    return false;
                }
            }

            try (PreparedStatement ps
                    = conn.prepareStatement(historial)) {

                ps.setInt(1, idReserva);
                ps.setString(2, estadoAnterior);
                ps.setString(
                        3,
                        "Cancelación realizada por el cliente"
                );

                if (ps.executeUpdate() != 1) {
                    conn.rollback();
                    return false;
                }
            }

            conn.commit();
            return true;

        } catch (SQLException e) {

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            System.err.println(
                    "Error al cancelar la reserva: "
                    + e.getMessage()
            );

            e.printStackTrace();
            return false;

        } finally {

            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

}
