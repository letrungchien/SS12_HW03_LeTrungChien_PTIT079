package com.example.bank.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Lớp xử lý logic kiểm tra ràng buộc số Căn cước công dân (Citizen ID).
 * Xác thực chuỗi đầu vào phải chứa đúng 12 chữ số từ 0 đến 9.
 *
 * @author Antigravity
 */
public class CitizenIdValidator implements ConstraintValidator<CitizenId, String> {

    private static final String CITIZEN_ID_REGEX = "^[0-9]{12}$";

    @Override
    public void initialize(CitizenId constraintAnnotation) {
        // Khởi tạo các giá trị cấu hình nếu cần
    }

    /**
     * Logic kiểm tra tính hợp lệ của số CCCD.
     *
     * @param value giá trị chuỗi CCCD nhận được từ request
     * @param context context validation
     * @return true nếu hợp lệ (null cũng được tính là hợp lệ để kết hợp với @NotNull/@NotBlank)
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // Cho phép giá trị null đi qua để @NotBlank xử lý riêng nếu muốn, 
        // hoặc bắt buộc validate nếu có giá trị.
        if (value == null) {
            return true;
        }
        
        // Kiểm tra xem chuỗi có khớp hoàn toàn với regex 12 chữ số hay không
        return value.matches(CITIZEN_ID_REGEX);
    }
}
