package org.example;

import org.example.config.AppConfig;
import org.example.model.SystemConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        // Khởi tạo Container với lớp cấu hình Java
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Lấy Bean SystemConfig từ Container
        SystemConfig config = context.getBean(SystemConfig.class);
        
        // Hiển thị thông tin cấu hình
        config.displayConfig();
        
        // Hiển thị thêm thông tin chi tiết
        System.out.println("\n=== Bandwidth Monitoring System ===");
        System.out.println("System successfully initialized!");
        System.out.println("Branch: " + config.getBranchName());
        System.out.println("Operating Hours: " + config.getOpeningHour() + " - " + config.getClosingHour());
        System.out.println("Current Bandwidth Usage: 750 Mbps");
        System.out.println("Status: Normal (Below " + config.getWarningThreshold() + "% threshold)");
        
        // Đóng context để giải phóng tài nguyên
        ((AnnotationConfigApplicationContext) context).close();
    }
}
