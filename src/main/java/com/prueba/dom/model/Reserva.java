package com.prueba.dom.model;

public class Reserva {

    private int idReserva;
    private int idUsuario;
    private int idVehiculo;
    private String fechaInicio;
    private String fechaFin;
    private String mensaje;
    private String estadoReserva;
    private String fechaRegistro;
    // Campos de display (JOINs)
    private String nombreVehiculo;
    private String nombresUsuario;
    private String apellidosUsuario;

    public int getIdReserva() { return idReserva; }
    public void setIdReserva(int idReserva) { this.idReserva = idReserva; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }
    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public String getEstadoReserva() { return estadoReserva; }
    public void setEstadoReserva(String estadoReserva) { this.estadoReserva = estadoReserva; }
    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public String getNombreVehiculo() { return nombreVehiculo; }
    public void setNombreVehiculo(String nombreVehiculo) { this.nombreVehiculo = nombreVehiculo; }
    public String getNombresUsuario() { return nombresUsuario; }
    public void setNombresUsuario(String nombresUsuario) { this.nombresUsuario = nombresUsuario; }
    public String getApellidosUsuario() { return apellidosUsuario; }
    public void setApellidosUsuario(String apellidosUsuario) { this.apellidosUsuario = apellidosUsuario; }
}
