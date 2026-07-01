package com.example.bank.dto;

import com.example.bank.entity.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO chứa thông tin phản hồi sau khi đăng ký tài khoản thành công.
 *
 * @author Antigravity
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountRegisterResponse {

    /**
     * ID hệ thống của tài khoản vừa tạo
     */
    private Long accountId;

    /**
     * Số tài khoản ngân hàng được sinh ngẫu nhiên gồm 10 chữ số
     */
    private String accountNumber;

    /**
     * Trạng thái hiện tại của tài khoản (mặc định PENDING)
     */
    private AccountStatus status;
}
