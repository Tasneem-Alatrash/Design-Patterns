public class Main {
    public static void main(String[] args) {

        NotificationService notification;

        notification = new SMSService();
        notification.notifyUser("Hello ");

        notification = new EmailService();
        notification.notifyUser("Hello every one");

        notification = new WhatsAppService();
        notification.notifyUser("Hello Tasneem");
    }
}