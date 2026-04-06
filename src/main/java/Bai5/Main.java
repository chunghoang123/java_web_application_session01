package Bai5;


import org.example.config.AppConfig;
import org.example.model.SystemConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo Spring Container từ class AppConfig
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // 2. Lấy Bean SystemConfig ra từ Container
        SystemConfig config = context.getBean(SystemConfig.class);

        // 3. Thực thi phương thức để kiểm tra kết quả
        config.displayConfig();
    }
}