package com.example.bank.service;

import com.example.bank.dto.AccountRegisterRequest;
import com.example.bank.dto.AccountRegisterResponse;

/**
 * Interface định nghĩa các nghiệp vụ liên quan đến tài khoản ngân hàng.
 *
 * @author Antigravity
 */
public interface AccountService {

    /**
     * Thực hiện nghiệp vụ đăng ký mở tài khoản cơ bản.
     *
     * @param request thông tin yêu cầu đăng ký mở tài khoản
     * @return DTO chứa kết quả đăng ký thành công bao gồm ID, số tài khoản và trạng thái
     */
    AccountRegisterResponse registerAccount(AccountRegisterRequest request);
}
