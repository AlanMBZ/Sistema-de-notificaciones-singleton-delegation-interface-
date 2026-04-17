package com.notificaciones.servicios;

import com.notificaciones.interfaces.Notificacion;

public class ServicioNotificacion {

    private Notificacion notificacion;

    public ServicioNotificacion(Notificacion notificacion) {
        this.notificacion = notificacion;
    }

    public String notificar(String mensaje, String destinatario) {
        return notificacion.enviar(mensaje, destinatario);
    }
}