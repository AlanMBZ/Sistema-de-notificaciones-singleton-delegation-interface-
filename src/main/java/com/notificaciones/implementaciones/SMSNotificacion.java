package com.notificaciones.implementaciones;

import com.notificaciones.interfaces.Notificacion;

public class SMSNotificacion implements Notificacion {

    @Override
    public String enviar(String mensaje, String destinatario) {
        return "SMS enviado a " + destinatario + ": " + mensaje;
    }
}