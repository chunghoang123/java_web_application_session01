package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Person videCoding() {
        Person nguyenNhatMinh = new Person();
        nguyenNhatMinh.setAge(12);
        nguyenNhatMinh.setName("Nguyen Nhat Minh");
        nguyenNhatMinh.setGender(true);
        return nguyenNhatMinh;
    }
}