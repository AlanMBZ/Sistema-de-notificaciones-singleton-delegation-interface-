package com.notificaciones.implementaciones;

import com.notificaciones.interfaces.Notificacion;
import com.notificaciones.singleton.Configuracion;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailNotificacion implements Notificacion {

    @Override
    public String enviar(String mensaje, String destinatario) {

        Configuracion config = Configuracion.getInstancia();

        String usuario = config.getCorreo();
        String password = config.getPassword();

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", config.getHost());
        props.put("mail.smtp.port", config.getPuerto());

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(usuario, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(usuario));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(destinatario)
            );
            message.setSubject("Notificación del sistema");
            message.setText(mensaje);

            Transport.send(message);

            return "Email enviado a " + destinatario;

        } catch (MessagingException e) {
            e.printStackTrace();
            return "Error al enviar email";
        }
    }
}