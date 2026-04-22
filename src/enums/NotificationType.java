package enums;

public enum NotificationType {
    GRADE_PUBLICATION("Publicación de Calificaciones"),
    TUITION_PAYMENT_REMINDER("Recordatorio de Pago de Matrícula"),
    CLASS_CANCELLATION("Aviso de Cancelación de Clase"),
    EVENT_REGISTRATION_CONFIRMATION("Confirmación de Inscripción a Evento Académico");

    private final String description;

    NotificationType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
