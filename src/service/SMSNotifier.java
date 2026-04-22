package service;

import enums.NotificationStatus;
import model.Notification;
import java.time.LocalDateTime;

public class SMSNotifier implements Notifier {
    private static final String CHANNEL_NAME = "Mensaje de Texto (SMS)";
    private static final int SMS_MAX_LENGTH = 160;
    @Override
    public void send(Notification notification) {
        try {
            String phoneNumber = notification.getRecipient().getPhoneNumber();
            String recipientName = notification.getRecipient().getFullName();

            String smsMessage = prepareMessage(notification.getMessage());

            System.out.println("ENVIO POR MENSAJE DE TEXTO");
            System.out.println("Codigo: " + notification.getCode());
            System.out.println("Para: " + recipientName + " (" + phoneNumber + ")");
            System.out.println("Tipo: " + notification.getType().getDescription());
            System.out.println("SMS: " + smsMessage);
            System.out.println("Caracteres: " + smsMessage.length() + "/" + SMS_MAX_LENGTH);

            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());

            System.out.println();

        } catch (Exception e) {
            notification.setStatus(NotificationStatus.FAILED);
            System.err.println("Error al enviar SMS: " + e.getMessage());
        }
    }

    @Override
    public String getChannelName() {
        return CHANNEL_NAME;
    }

    private String prepareMessage(String originalMessage) {
        if (originalMessage.length() > SMS_MAX_LENGTH) {
            return originalMessage.substring(0, SMS_MAX_LENGTH - 3) + "...";
        }
        return originalMessage;
    }
}
