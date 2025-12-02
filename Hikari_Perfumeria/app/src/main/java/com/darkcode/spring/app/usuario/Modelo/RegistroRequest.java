package com.darkcode.spring.app.usuario.Modelo;

public class RegistroRequest {

    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String correo;
    private String contrasena;
    private String imagenPerfilUri;

    // ---- GETTERS ----
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getImagenPerfilUri() {
        return imagenPerfilUri;
    }

    // ---- SETTERS ----
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setImagenPerfilUri(String imagenPerfilUri) {
        this.imagenPerfilUri = imagenPerfilUri;
    }
}
