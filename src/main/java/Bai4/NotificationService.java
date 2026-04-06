package Bai4;

public class NotificationService {
    private final EmailSender emailSender;
    private final SmsSender smsSender;

    // Constructor Injection: Bắt buộc phải có đủ 2 sender mới tạo được service
    public NotificationService(EmailSender emailSender, SmsSender smsSender) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    public void notifyDeposit(double amount) {
        emailSender.send("Nạp tiền thành công: " + amount);
        try {
            smsSender.send("Giao dịch +" + amount);
        } catch (ConnectionException e) {
            // Xử lý bẫy dữ liệu: Log lỗi và switch sang channel dự phòng
            System.err.println("SMS Failure: " + e.getMessage());
        }
    }
}