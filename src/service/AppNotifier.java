package service;

import enums.NotificationStatus;
import model.Notification;
import java.time.LocalDateTime;

public class AppNotifier implements Notifier {
    private static final String CHANNEL_NAME = "Notificación en App Móvil";
    @Override
    public void send(Notification notification) {
        try {
            String deviceToken = notification.getRecipient().getDeviceToken();
            String recipientName = notification.getRecipient().getFullName();

            if (deviceToken == null || deviceToken.isEmpty()) {
                throw new IllegalStateException(
                    "El usuario " + recipientName + " no tiene un token de dispositivo registrado."
                );
            }

            String pushTitle = buildPushTitle(notification);

            System.out.println("ENVIO POR NOTIFICACION EN APP MOVIL");
            System.out.println("Codigo: " + notification.getCode());
            System.out.println("Para: " + recipientName);
            System.out.println("Token: " + maskToken(deviceToken));
            System.out.println("Titulo Push: " + pushTitle);
            System.out.println("Tipo: " + notification.getType().getDescription());
            System.out.println("Mensaje: " + notification.getMessage());

            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());

            System.out.println();

        } catch (Exception e) {
            notification.setStatus(NotificationStatus.FAILED);
            System.err.println("Error al enviar notificacion push: " + e.getMessage());
            System.out.println();
        }
    }

    @Override
    public String getChannelName() {
        return CHANNEL_NAME;
    }

    private String buildPushTitle(Notification notification) {
        return "Universidad - " + notification.getType().getDescription();
    }

    private String maskToken(String token) {
        if (token.length() <= 8) {
            return "****";
        }
        return token.substring(0, 4) + "..." + token.substring(token.length() - 4);
    }
}
