package main;

import enums.NotificationType;
import model.Notification;
import model.User;
import service.*;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();

        User student1 = new User(
            "USR-001",
            "Ana María López",
            "ana.lopez@universidad.edu",
            "+573001234567",
            "device_token_abc123xyz"
        );

        User student2 = new User(
            "USR-002",
            "Carlos Eduardo Pérez",
            "carlos.perez@universidad.edu",
            "+573109876543",
            "device_token_def456uvw"
        );

        User student3 = new User(
            "USR-003",
            "María Fernanda Díaz",
            "mf.diaz@universidad.edu",
            "+573207654321",
            ""
        );

        Notifier emailNotifier = new EmailNotifier();
        Notifier smsNotifier   = new SMSNotifier();
        Notifier appNotifier   = new AppNotifier();

        System.out.println("SISTEMA DE NOTIFICACIONES - UNIVERSIDAD");
        System.out.println();

        System.out.println("ESCENARIO 1: Publicación de calificaciones (Email)");
        System.out.println();

        Notification gradeNotification = notificationService.createNotification(
            student1,
            "Estimada Ana María, tus calificaciones del semestre han sido publicadas. " +
            "Ingresa al portal académico para consultarlas.",
            NotificationType.GRADE_PUBLICATION
        );

        notificationService.sendNotification(emailNotifier, gradeNotification);

        System.out.println("ESCENARIO 2: Recordatorio de pago de matrícula (SMS)");
        System.out.println();

        Notification paymentNotification = notificationService.createNotification(
            student2,
            "Carlos, recuerda que tienes un pago de matrícula pendiente. " +
            "Fecha límite: 30 de enero. Evita sanciones académicas.",
            NotificationType.TUITION_PAYMENT_REMINDER
        );

        notificationService.sendNotification(smsNotifier, paymentNotification);

        System.out.println("ESCENARIO 3: Aviso de cancelación de clase (App)");
        System.out.println();

        Notification cancellationNotification = notificationService.createNotification(
            student1,
            "Ana María, la clase de Cálculo Diferencial del día de hoy " +
            "ha sido cancelada. El docente reprogramará la sesión.",
            NotificationType.CLASS_CANCELLATION
        );

        notificationService.sendNotification(appNotifier, cancellationNotification);

        System.out.println("ESCENARIO 4: Inscripción a evento (Email + SMS + App)");
        System.out.println();

        Notification eventNotification = notificationService.createNotification(
            student2,
            "Carlos, tu inscripción al Congreso de Ciencias fue confirmada. " +
            "Fecha: 15 de febrero. Lugar: Auditorio Principal.",
            NotificationType.EVENT_REGISTRATION_CONFIRMATION
        );

        List<Notifier> allChannels = Arrays.asList(emailNotifier, smsNotifier, appNotifier);
        notificationService.sendToMultipleChannels(allChannels, eventNotification);

        System.out.println("ESCENARIO 5: App a usuario sin token (manejo de error)");
        System.out.println();

        Notification errorNotification = notificationService.createNotification(
            student3,
            "María Fernanda, tus calificaciones están disponibles.",
            NotificationType.GRADE_PUBLICATION
        );

        notificationService.sendNotification(appNotifier, errorNotification);

        notificationService.printHistory();

        System.out.println("Para agregar WhatsAppNotifier:");
        System.out.println("  1. Crea: service/WhatsAppNotifier.java implements Notifier");
        System.out.println("  2. Úsalo: Notifier wa = new WhatsAppNotifier();");
        System.out.println("  3. Envía: notificationService.sendNotification(wa, notification);");
        System.out.println();
        System.out.println("Archivos que tocas: WhatsAppNotifier.java (nuevo)");
        System.out.println("Archivos que no tocas: Notifier.java, NotificationService.java,");
        System.out.println("EmailNotifier.java, SMSNotifier.java, AppNotifier.java,");
        System.out.println("Notification.java, User.java, Main.java");
    }
}
