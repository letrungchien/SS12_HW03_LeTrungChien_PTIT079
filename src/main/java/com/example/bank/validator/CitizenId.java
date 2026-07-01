package com.example.bank.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

/**
 * Annotation tùy chỉnh dùng để validate số Căn cước công dân (CCCD).
 * Yêu cầu: Đúng 12 ký tự số.
 *
 * @author Antigravity
 */
@Documented
@Constraint(validatedBy = CitizenIdValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface CitizenId {

    /**
     * Thông báo lỗi mặc định khi validation thất bại
     */
    String message() default "Số CCCD không hợp lệ. Phải bao gồm đúng 12 chữ số.";

    /**
     * Cho phép phân nhóm validation
     */
    Class<?>[] groups() default {};

    /**
     * Payload đi kèm để mang thêm metadata
     */
    Class<? extends Payload>[] payload() default {};
}
