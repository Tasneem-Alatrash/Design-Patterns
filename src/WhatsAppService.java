public class WhatsAppService extends NotificationService{
    @Override
    protected Notification createNotification() {
        return new WhatsAppNotification();
    }
}
