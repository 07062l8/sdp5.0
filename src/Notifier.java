//Common interface for all notification services.
//This ensures that every service implements the same contract.
public interface Notifier {
    void send(String recipient, String subject, String message);
}
