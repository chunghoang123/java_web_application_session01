package BaiThucHanh;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("BaiThucHanh") // Ra lệnh cho Spring quét toàn bộ các class trong package này
public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo Container (Bộ máy Spring)
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class);

        // 2. Lấy Bean PlaySessionService ra để sử dụng (Không dùng lệnh 'new')
        PlaySessionService sessionService = context.getBean(PlaySessionService.class);

        System.out.println("========== CYBER CENTER STARTING ==========");

        // TH 1: Người chơi thường, sắp hết tiền
        sessionService.checkBalanceAndNotify("Gamer_01", 3500, false);

        // TH 2: Người chơi VIP, sắp hết tiền
        sessionService.checkBalanceAndNotify("VIP_Pro", 4900, true);

        // TH 3: Bẫy dữ liệu - Số dư âm
        sessionService.checkBalanceAndNotify("Hacker_Lỏ", -500, false);

        // TH 4: Đủ tiền
        sessionService.checkBalanceAndNotify("Rich_Kid", 20000, true);

        // 3. Đóng Container khi xong việc
        context.close();
    }
}