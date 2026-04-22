package service;

import model.Notification;
import model.User;
import enums.NotificationType;
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notificationHistory;
    public NotificationService() {
        this.notificationHistory = new ArrayList<>();
    }

    public void sendNotification(Notifier notifier, Notification notification) {
        System.out.println("Procesando notificacion [" + notification.getCode() + "] via canal: " +
                           notifier.getChannelName());
        notifier.send(notification);
        notificationHistory.add(notification);
    }

    public void sendToMultipleChannels(List<Notifier> notifiers, Notification notification) {
        System.out.println("Enviando notificacion [" + notification.getCode() + "] por " +
                           notifiers.size() + " canal(es)...");
        System.out.println();
        for (Notifier notifier : notifiers) {
            sendNotification(notifier, notification);
        }
    }

    public Notification createNotification(User recipient, String message, NotificationType type) {
        String code = generateCode(type);
        return new Notification(code, recipient, message, type);
    }

    public List<Notification> getNotificationHistory() {
        return notificationHistory;
    }

    public void printHistory() {
        System.out.println("HISTORIAL DE NOTIFICACIONES");

        if (notificationHistory.isEmpty()) {
            System.out.println("No hay notificaciones registradas.");
        } else {
            for (int i = 0; i < notificationHistory.size(); i++) {
                System.out.println((i + 1) + ". " + notificationHistory.get(i));
            }
        }

        System.out.println("Total: " + notificationHistory.size() + " notificacion(es).");
        System.out.println();
    }

    private String generateCode(NotificationType type) {
        return "NOT-" + type.name().substring(0, 3) + "-" + System.currentTimeMillis();
    }
}
