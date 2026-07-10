package com.prueba.dom.model;

public class Usuario {

    private int idUsuario;
    private String nombres;
    private String apellidos;
    private String correo;
    private String password;
    private String telefono;
    private String direccion;
    private int idRol;
    private String estado;

    public Usuario() {}

    public Usuario(String nombres, String apellidos, String correo, String password,
                   String telefono, String direccion, int idRol) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.password = password;
        this.telefono = telefono;
        this.direccion = direccion;
        this.idRol = idRol;
        this.estado = "activo";
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public int getIdRol() { return idRol; }
    public void setIdRol(int idRol) { this.idRol = idRol; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
