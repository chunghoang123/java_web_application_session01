package BaiThucHanh;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PlaySessionService {
    private final NotificationService vipNotify;
    private final NotificationService normalNotify;

    // Constructor Injection: Spring tu dong tiem cac Bean tuong ung vao
    public PlaySessionService(@Qualifier("vipNotify") NotificationService vipNotify,
                              @Qualifier("normalNotify") NotificationService normalNotify) {
        this.vipNotify = vipNotify;
        this.normalNotify = normalNotify;
    }

    public void checkBalanceAndNotify(String username, double balance, boolean isVip) {
        // --- BAY DU LIEU ---
        if (username == null || username.isEmpty()) {
            System.err.println("[LOI] Ten nguoi dung khong duoc de trong!");
            return;
        }
        if (balance < 0) {
            System.err.println("[LOI] So du cua " + username + " bi am (" + balance + "). Can kiem tra he thong!");
            return;
        }

        // --- LOGIC CANH BAO ---
        if (balance < 5000) {
            if (isVip) {
                vipNotify.sendWarning(username);
            } else {
                normalNotify.sendWarning(username);
            }
        } else {
            System.out.println("[INFO] " + username + " hien co " + balance + "d. Trang thai: An toan.");
        }
    }
}