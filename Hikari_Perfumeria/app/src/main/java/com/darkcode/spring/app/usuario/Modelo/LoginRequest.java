package com.darkcode.spring.app.usuario.Modelo;

public class LoginRequest {

    private String correo;
    private String contrasena;

    // ---- GETTERS ----
    public String getCorreo() {
        return correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    // ---- SETTERS ----
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
