package BaiThucHanh;

import org.springframework.stereotype.Component;

@Component("normalNotify")
public class NormalNotification implements NotificationService {
    @Override
    public void sendWarning(String username) {
        // Khu thuong: Phat am thanh canh bao qua tai nghe
        System.out.println("[AM THANH] 'Ting ting!' - Gamer " + username + " chu y: Tai khoan con duoi 5.000 VND!");
    }
}