package com.example.bank.exception;

/**
 * Ngoại lệ tùy chỉnh cho các lỗi vi phạm quy tắc nghiệp vụ hệ thống.
 * Ví dụ: Trùng lặp email, số điện thoại, CCCD.
 *
 * @author Antigravity
 */
public class BusinessException extends RuntimeException {

    /**
     * Khởi tạo BusinessException với thông điệp lỗi cụ thể
     *
     * @param message thông điệp lỗi chi tiết
     */
    public BusinessException(String message) {
        super(message);
    }
}
