package com.example.bank.service.impl;

import com.example.bank.dto.AccountRegisterRequest;
import com.example.bank.dto.AccountRegisterResponse;
import com.example.bank.entity.Account;
import com.example.bank.entity.AccountStatus;
import com.example.bank.exception.BusinessException;
import com.example.bank.repository.AccountRepository;
import com.example.bank.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Lớp triển khai các nghiệp vụ của AccountService.
 * Xử lý chính logic đăng ký, kiểm tra trùng lặp và tự động sinh số tài khoản.
 *
 * @author Antigravity
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    /**
     * Thực hiện đăng ký mở tài khoản ngân hàng cơ bản.
     * Logic nghiệp vụ:
     * 1. Kiểm tra trùng lặp thông tin (Số điện thoại, Email, CCCD).
     * 2. Sinh số tài khoản ngẫu nhiên gồm 10 số, đảm bảo tính duy nhất.
     * 3. Lưu thông tin vào Database với trạng thái mặc định là PENDING.
     * 4. Trả về thông tin kết quả.
     *
     * @param request thông tin yêu cầu đăng ký
     * @return kết quả đăng ký
     * @throws BusinessException nếu phát hiện trùng lặp thông tin
     */
    @Override
    @Transactional
    public AccountRegisterResponse registerAccount(AccountRegisterRequest request) {
        log.info("Bắt đầu xử lý đăng ký tài khoản cho khách hàng: {}", request.getFullName());

        // --- BƯỚC 1: KIỂM TRA TRÙNG LẶP THÔNG TIN ---
        
        // Kiểm tra trùng số điện thoại
        if (accountRepository.existsByPhone(request.getPhone())) {
            log.warn("Đăng ký thất bại. Số điện thoại đã tồn tại: {}", request.getPhone());
            throw new BusinessException("Số điện thoại này đã được sử dụng để đăng ký tài khoản.");
        }

        // Kiểm tra trùng địa chỉ email
        if (accountRepository.existsByEmail(request.getEmail())) {
            log.warn("Đăng ký thất bại. Email đã tồn tại: {}", request.getEmail());
            throw new BusinessException("Địa chỉ email này đã được sử dụng để đăng ký tài khoản.");
        }

        // Kiểm tra trùng số Căn cước công dân (citizenId)
        if (accountRepository.existsByCitizenId(request.getCitizenId())) {
            log.warn("Đăng ký thất bại. Số CCCD đã tồn tại: {}", request.getCitizenId());
            throw new BusinessException("Số CCCD này đã được đăng ký trên hệ thống.");
        }

        // --- BƯỚC 2: SINH SỐ TÀI KHOẢN DUY NHẤT (10 CHỮ SỐ) ---
        String accountNumber = generateUniqueAccountNumber();
        log.info("Đã sinh số tài khoản duy nhất: {}", accountNumber);

        // --- BƯỚC 3: KHỞI TẠO ENTITY VÀ LƯU VÀO DATABASE ---
        Account account = Account.builder()
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .citizenId(request.getCitizenId())
                .accountNumber(accountNumber)
                .status(AccountStatus.PENDING) // Trạng thái mặc định sau đăng ký là PENDING (Chờ duyệt)
                .build();

        Account savedAccount = accountRepository.save(account);
        log.info("Đăng ký tài khoản thành công. ID tài khoản: {}, Số tài khoản: {}", 
                savedAccount.getId(), savedAccount.getAccountNumber());

        // --- BƯỚC 4: CHUYỂN ĐỔI ENTITY SANG DTO PHẢN HỒI ---
        return AccountRegisterResponse.builder()
                .accountId(savedAccount.getId())
                .accountNumber(savedAccount.getAccountNumber())
                .status(savedAccount.getStatus())
                .build();
    }

    /**
     * Hàm nội bộ tự động sinh số tài khoản ngẫu nhiên gồm 10 chữ số.
     * Sử dụng vòng lặp do-while để kiểm tra tính duy nhất trong database.
     *
     * @return số tài khoản 10 chữ số ngẫu nhiên không trùng lặp
     */
    private String generateUniqueAccountNumber() {
        String accountNumber;
        boolean exists;
        int attempts = 0;
        
        do {
            // Sinh số ngẫu nhiên từ 1,000,000,000 đến 9,999,999,999
            long number = ThreadLocalRandom.current().nextLong(1000000000L, 10000000000L);
            accountNumber = String.valueOf(number);
            
            // Kiểm tra trùng lặp trong cơ sở dữ liệu
            exists = accountRepository.existsByAccountNumber(accountNumber);
            attempts++;
            
            // Đề phòng vòng lặp vô hạn (rất khó xảy ra nhưng nên có để đảm bảo an toàn)
            if (attempts > 100) {
                log.error("Vượt quá số lần thử sinh số tài khoản duy nhất.");
                throw new BusinessException("Hệ thống quá tải khi sinh số tài khoản. Vui lòng thử lại sau.");
            }
        } while (exists);

        return accountNumber;
    }
}
