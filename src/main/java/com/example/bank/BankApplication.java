package com.example.bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Lớp chạy chính của ứng dụng Ngân hàng (Spring Boot application context entry point).
 *
 * @author Antigravity
 */
@SpringBootApplication
public class BankApplication {

    /**
     * Phương thức khởi chạy ứng dụng.
     *
     * @param args tham số dòng lệnh truyền vào khi chạy
     */
    public static void main(String[] args) {
        SpringApplication.run(BankApplication.class, args);
    }
}
