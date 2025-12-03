package com.example.proyecto.entidades;

public class login {
    private Integer idUsuario;
    private String nombre;
    private String mensaje;

    public login(Integer idUsuario, String nombre, String mensaje) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.mensaje = mensaje;
    }

    // Getters y Setters
    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
