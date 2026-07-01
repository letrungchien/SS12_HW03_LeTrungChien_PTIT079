package com.example.bank.controller;

import com.example.bank.dto.AccountRegisterRequest;
import com.example.bank.dto.AccountRegisterResponse;
import com.example.bank.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller cung cấp các REST API endpoints quản lý tài khoản.
 *
 * @author Antigravity
 */
@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Slf4j
public class AccountController {

    private final AccountService accountService;

    /**
     * Endpoint API cho chức năng "Đăng ký mở tài khoản cơ bản".
     * Nhận dữ liệu dưới dạng JSON, kiểm tra tính hợp lệ và tiến hành đăng ký.
     *
     * @param request DTO chứa dữ liệu yêu cầu đăng ký (được validate bởi @Valid)
     * @return ResponseEntity chứa thông tin tài khoản được tạo kèm theo HTTP Status 201 Created
     */
    @PostMapping("/register")
    public ResponseEntity<AccountRegisterResponse> registerAccount(@Valid @RequestBody AccountRegisterRequest request) {
        log.info("Nhận yêu cầu đăng ký tài khoản từ REST API: {}", request.getEmail());
        
        // Gọi Service xử lý nghiệp vụ đăng ký tài khoản
        AccountRegisterResponse response = accountService.registerAccount(request);
        
        // Trả về thông tin và HTTP status code 201 (Created)
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
