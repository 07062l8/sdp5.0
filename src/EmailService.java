//Concrete implementation of Notifier for sending Email notifications.
public class EmailService implements Notifier {
    @Override
    public void send(String to, String subject, String body) {
        System.out.println("[EMAIL] To: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
        System.out.println("Status: SENT\n");
    }
}
