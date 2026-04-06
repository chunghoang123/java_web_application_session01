package Bai5.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example")
// Spring sẽ quét tất cả các class có @Component trong package org.example và các package con
public class AppConfig {
}