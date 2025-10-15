//Facade class that provides a unified interface to different notification services.
//Client code interacts only with this class, without worrying about the complexity of subsystems.
public class NotificationFacade {
    private final Notifier emailService;
    private final Notifier smsService;
    private final Notifier pushService;

    //Constructor initializes all subsystems
    public NotificationFacade() {
        this.emailService = new EmailService();
        this.smsService = new SMSService();
        this.pushService = new PushService();
    }

    //Sends a notification using the chosen type.
    public void sendNotification(NotificationType type, String recipient, String subject, String message) {
        switch (type) {
            case EMAIL -> emailService.send(recipient, subject, message);
            case SMS -> smsService.send(recipient, subject, message);
            case PUSH -> pushService.send(recipient, subject, message);
            default -> throw new IllegalArgumentException("Unsupported notification type: " + type);
        }
    }
}
