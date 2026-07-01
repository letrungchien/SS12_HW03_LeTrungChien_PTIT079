package com.example.bank.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Lớp cấu trúc dữ liệu trả về cho Client khi xảy ra lỗi trong hệ thống.
 * Cung cấp thông tin chi tiết về mã lỗi, thông điệp và các trường validate sai.
 *
 * @author Antigravity
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    /**
     * Thời điểm xảy ra lỗi
     */
    private LocalDateTime timestamp;

    /**
     * HTTP Status code (ví dụ: 400, 500)
     */
    private int status;

    /**
     * Tên mã lỗi HTTP (ví dụ: Bad Request, Internal Server Error)
     */
    private String error;

    /**
     * Thông điệp giải thích lỗi
     */
    private String message;

    /**
     * Chi tiết các lỗi Validation (nếu có), ánh xạ tên trường -> nội dung lỗi
     */
    private Map<String, String> details;
}
