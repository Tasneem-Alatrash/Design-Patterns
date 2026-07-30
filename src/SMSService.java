public class SMSService extends NotificationService{
    @Override
    protected Notification createNotification() {
        return new SMSNotification();
    }
}
