package com.notificaciones.controller;

import com.notificaciones.implementaciones.EmailNotificacion;
import com.notificaciones.implementaciones.SMSNotificacion;
import com.notificaciones.interfaces.Notificacion;
import com.notificaciones.servicios.ServicioNotificacion;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class NotificacionController {

    @FXML private TextField mensajeField;
    @FXML private ComboBox<String> tipoCombo;
    @FXML private Label resultadoLabel;
    @FXML private ListView<String> historialList;
    @FXML private TextField correoField;

    @FXML
    public void initialize() {
        tipoCombo.getItems().addAll("Email", "SMS");
        tipoCombo.setValue("Email");
    }

    @FXML
    private void enviarNotificacion() {

        String mensaje = mensajeField.getText();
        String tipo = tipoCombo.getValue();
        String destinatario = correoField.getText();

        if (mensaje.isEmpty() || destinatario.isEmpty()) {
            resultadoLabel.setText("Completa todos los campos");
            return;
        }

        Notificacion notificacion;

        if ("SMS".equals(tipo)) {
            notificacion = new SMSNotificacion();
        } else {
            notificacion = new EmailNotificacion();
        }

        ServicioNotificacion servicio = new ServicioNotificacion(notificacion);
        String resultado = servicio.notificar(mensaje, destinatario);

        resultadoLabel.setText(resultado);

        historialList.getItems().add(resultado);
    }
}