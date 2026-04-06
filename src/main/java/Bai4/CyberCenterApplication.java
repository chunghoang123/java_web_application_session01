package Bai4;

public class CyberCenterApplication {
    public static void main(String[] args) {
        EmailSender emailSender = new EmailServiceImpl();
        SmsSender smsSender = new SmsServiceImpl();
        
        NotificationService notificationService = new NotificationService(emailSender, smsSender);
        
        notificationService.notifyDeposit(100.50);
    }
}

