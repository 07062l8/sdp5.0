//Concrete implementation of Notifier for sending Push notifications.
public class PushService implements Notifier {
    @Override
    public void send(String deviceId, String subject, String message) {
        System.out.println("[PUSH] Device: " + deviceId);
        System.out.println("Message: " + message);
        System.out.println("Status: SENT\n");
    }
}
