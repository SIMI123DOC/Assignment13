
public interface Notifier {

    // Abstract method
    void sendNotification(String message);

    // Default method
    default void notificationStatus() {
        System.out.println("Notification sent successfully");
    }

    // Static method
    static void notificationInfo() {
        System.out.println("Customer Notification System");
    }
}