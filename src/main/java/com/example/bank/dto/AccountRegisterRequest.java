package com.example.bank.dto;

import com.example.bank.validator.CitizenId;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO chứa thông tin yêu cầu đăng ký mở tài khoản ngân hàng.
 * Chứa các validation annotation để kiểm tra tính hợp lệ của dữ liệu đầu vào.
 *
 * @author Antigravity
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountRegisterRequest {

    /**
     * Họ và tên đầy đủ của khách hàng.
     * Không được để trống hoặc chỉ chứa khoảng trắng.
     */
    @NotBlank(message = "Họ và tên không được để trống.")
    private String fullName;

    /**
     * Số điện thoại của khách hàng.
     * Phải tuân theo định dạng số điện thoại Việt Nam hợp lệ (đầu số 0 hoặc +84, tiếp theo là 9 chữ số).
     */
    @NotBlank(message = "Số điện thoại không được để trống.")
    @Pattern(
        regexp = "^(0|\\+84)[3|5|7|8|9][0-9]{8}$", 
        message = "Số điện thoại không đúng định dạng Việt Nam (ví dụ: 0912345678 hoặc +84912345678)."
    )
    private String phone;

    /**
     * Địa chỉ Email liên hệ.
     * Phải đúng định dạng RFC chuẩn.
     */
    @NotBlank(message = "Địa chỉ email không được để trống.")
    @Email(message = "Địa chỉ email không đúng định dạng (ví dụ: example@domain.com).")
    private String email;

    /**
     * Số Căn cước công dân (CCCD).
     * Phải sử dụng custom validation để đảm bảo đúng 12 chữ số.
     */
    @NotBlank(message = "Số CCCD không được để trống.")
    @CitizenId(message = "Số CCCD không hợp lệ. Phải bao gồm đúng 12 chữ số.")
    private String citizenId;
}
