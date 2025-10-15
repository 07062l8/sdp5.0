// Concrete implementation of Notifier for sending SMS notifications.
public class SMSService implements Notifier {
    @Override
    public void send(String phoneNumber, String subject, String message) {
        System.out.println("[SMS] To: " + phoneNumber);
        System.out.println("Message: " + message);
        System.out.println("Status: SENT\n");
    }
}
