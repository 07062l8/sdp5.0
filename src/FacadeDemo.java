//Client class demonstrating the use of NotificationFacade.
public class FacadeDemo {
    public static void main(String[] args) {
        // Create facade instance
        NotificationFacade notifier = new NotificationFacade();

        notifier.sendNotification(NotificationType.EMAIL, "bob2417@gmail.com", "Welcome!", "Thanks for registering.");
        notifier.sendNotification(NotificationType.SMS, "+77001234567", null, "Your code is 1234");
        notifier.sendNotification(NotificationType.PUSH, "device123", null, "You have a new message!");
    }
}
