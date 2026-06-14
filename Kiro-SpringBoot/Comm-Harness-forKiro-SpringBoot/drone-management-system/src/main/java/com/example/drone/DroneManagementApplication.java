package com.example.drone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

/**
 * 无人机管理系统主应用程序
 */
@SpringBootApplication
@ServletComponentScan
public class DroneManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(DroneManagementApplication.class, args);
    }
}