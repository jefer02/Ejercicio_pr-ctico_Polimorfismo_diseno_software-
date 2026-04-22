

#Patrones de diseño utilizados

 Strategy
- Contexto: `NotificationService`
- Estrategias: `EmailNotifier`, `SMSNotifier`, `AppNotifier`
- Contrato común: `Notifier`
- Evidencia: `sendNotification(Notifier notifier, Notification notification)` delega el envío al canal recibido.

Open/Closed Principle (SOLID, aplicado como criterio de diseño)
- El sistema está abierto para extensión y cerrado para modificación en el flujo de envío.
- Para agregar un nuevo canal (por ejemplo `WhatsAppNotifier`), no se modifica `NotificationService`; solo se crea una nueva implementación de `Notifier`
