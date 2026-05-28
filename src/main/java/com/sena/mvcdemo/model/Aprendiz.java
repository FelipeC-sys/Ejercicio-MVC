package com.sena.mvcdemo.model;

public class Aprendiz {

    private String nombre;
    private String correo;

    public Aprendiz(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
}