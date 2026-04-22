package service;

import enums.NotificationStatus;
import model.Notification;
import java.time.LocalDateTime;

public class EmailNotifier implements Notifier {
    private static final String CHANNEL_NAME = "Correo Electrónico";
    @Override
    public void send(Notification notification) {
        try {
            String recipientEmail = notification.getRecipient().getEmail();
            String recipientName = notification.getRecipient().getFullName();

            System.out.println("ENVIO POR CORREO ELECTRONICO");
            System.out.println("Codigo: " + notification.getCode());
            System.out.println("Para: " + recipientName + " <" + recipientEmail + ">");
            System.out.println("Tipo: " + notification.getType().getDescription());
            System.out.println("Mensaje: " + notification.getMessage());

            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());

            System.out.println();

        } catch (Exception e) {
            notification.setStatus(NotificationStatus.FAILED);
            System.err.println("Error al enviar email: " + e.getMessage());
        }
    }

    @Override
    public String getChannelName() {
        return CHANNEL_NAME;
    }
}
