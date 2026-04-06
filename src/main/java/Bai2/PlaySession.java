package Bai2;

import org.springframework.stereotype.Component;
//Trong Spring Framework, khi bạn sử dụng annotation @Component mà không khai báo gì thêm, Bean đó mặc định sẽ
// có Scope là Singleton.
@Component
// LỖI: Thiếu khai báo Scope, mặc định là Singleton
public class PlaySession {
    private double playTime = 0;
}
//2. Giải thích tại sao Singleton gây ra lỗi tính nhầm tiền
//        Dựa trên cơ chế quản lý của IoC Container, lỗi này xảy ra do các nguyên nhân sau:
//
//        Tính duy nhất của Singleton: Khi một Bean là Singleton, Spring IoC Container chỉ tạo ra duy nhất một
//        đối tượng (instance) của lớp đó trong suốt vòng đời của ứng dụng.
//
//        Chia sẻ trạng thái (Shared State): Vì chỉ có một đối tượng PlaySession duy nhất, nên dù bạn có 100 máy
//        trạm hay 100 người dùng đăng nhập, tất cả các yêu cầu đều được trỏ về cùng một vùng nhớ chứa biến playTime.
//
//        Hiện tượng xung đột: Khi máy số 01 nạp giờ, giá trị playTime của đối tượng duy nhất này tăng lên.
//        Do máy số 02 cũng dùng chung đối tượng đó, nó sẽ thấy giá trị playTime đã bị thay đổi. Điều này dẫn
//        đến việc máy này chơi nhưng máy kia bị ảnh hưởng, gây ra tình trạng "tính tiền chung" cho toàn bộ quán net.