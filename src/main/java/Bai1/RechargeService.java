package Bai1;
//Đoạn code vi phạm nguyên lý thiết kế nằm ở Constructor của lớp RechargeService:
public class RechargeService {
    // Lỗi: Tự khởi tạo thủ công (Hard-code dependency)
//    this.gateway =newInternalPaymentGateway();
}
//2. Tại sao cách viết này làm mất tính linh hoạt?
      //Dựa vào nguyên lý IoC, cách viết này vi phạm nghiêm trọng khả năng mở rộng vì những lý do sau:
//
      //Sự phụ thuộc chặt chẽ (Tight Coupling): Lớp RechargeService đang nắm quyền kiểm soát việc khởi tạo đối tượng
// InternalPaymentGateway. Điều này có nghĩa là Service bị "buộc chặt" vào một loại cổng thanh toán duy nhất.
//
      //Vi phạm sự trừu tượng (Abstraction): Thay vì phụ thuộc vào một cái "khung" chung (Interface PaymentGateway),
        // lớp này lại phụ thuộc vào một "máy móc" cụ thể (InternalPaymentGateway).
//
        //Khó thay đổi và bảo trì: Theo yêu cầu nghiệp vụ, khách hàng muốn dùng Momo hoặc ZaloPay. Với cách viết cũ,
// mỗi khi muốn thêm một cổng thanh toán mới, bạn phải mở file RechargeService.java ra để sửa code. Trong các dự án lớn,
// việc sửa code trực tiếp vào các lớp nghiệp vụ sẵn có rất dễ gây lỗi dây chuyền (regression bugs).
//
       //Mất khả năng "Đảo ngược quyền điều khiển" (IoC): Đúng ra, RechargeService không nên quan tâm việc cổng thanh
// toán được tạo ra như thế nào. Quyền điều khiển này nên được giao cho một "người quản lý" bên ngoài
// (IoC Container hoặc lớp Main) để bơm (inject) cổng thanh toán phù hợp vào.
//

