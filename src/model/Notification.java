package model;

import enums.NotificationStatus;
import enums.NotificationType;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Notification {
    private String code;
    private User recipient;
    private String message;
    private LocalDateTime sentAt;
    private NotificationStatus status;
    private NotificationType type;

    public Notification(String code, User recipient, String message, NotificationType type) {
        this.code = code;
        this.recipient = recipient;
        this.message = message;
        this.type = type;
        this.status = NotificationStatus.PENDING;
        this.sentAt = LocalDateTime.now();
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public User getRecipient() {
        return recipient;
    }

    public void setRecipient(User recipient) {
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public NotificationStatus getStatus() {
        return status;
    }

    public void setStatus(NotificationStatus status) {
        this.status = status;
    }

    public NotificationType getType() {
        return type;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        String formattedDate = sentAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        return "Notification{" +
                "code='" + code + '\'' +
                ", recipient='" + recipient.getFullName() + '\'' +
                ", type=" + type.getDescription() +
                ", message='" + message + '\'' +
                ", sentAt=" + formattedDate +
                ", status=" + status.getLabel() +
                '}';
    }
}
