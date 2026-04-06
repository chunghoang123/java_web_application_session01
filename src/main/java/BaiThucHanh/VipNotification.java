package BaiThucHanh;

import org.springframework.stereotype.Component;

// Danh dau day la mot Bean va dat ten de de dang @Qualifier khi tiem (inject)
@Component("vipNotify")
public class VipNotification implements NotificationService {

    @Override
    public void sendWarning(String username) {
        // Nghiep vu danh rieng cho khu VIP: Chi hien Popup, khong gay on ao
        System.out.println("[HE THONG VIP] Dang hien thi thong bao Popup goc man hinh cho: " + username);
        System.out.println(">> Noi dung: Tai khoan cua ban sap het han. Vui long nap them de khong gian doan cuoc choi!");
    }
}