package enums;

public enum NotificationStatus {
    PENDING("Pendiente"),
    SENT("Enviada"),
    FAILED("Fallida");

    private final String label;

    NotificationStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
