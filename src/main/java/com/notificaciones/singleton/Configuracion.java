package com.notificaciones.singleton;

public class Configuracion {

    private static final Configuracion instancia = new Configuracion();

    private Configuracion() {}

    public static Configuracion getInstancia() {
        return instancia;
    }

    public String getCorreo() {
        return "tuc.tesco@gmail.com";
    }

    public String getPassword() {
        return "pwcoumtnpwqtftcc"; // el que generaste
    }

    public String getHost() {
        return "smtp.gmail.com";
    }

    public String getPuerto() {
        return "587";
    }
}