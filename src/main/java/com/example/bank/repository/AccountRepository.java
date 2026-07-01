package com.example.bank.repository;

import com.example.bank.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository xử lý các giao dịch với bảng accounts trong cơ sở dữ liệu.
 * Kế thừa JpaRepository để sử dụng các phương thức CRUD cơ bản.
 *
 * @author Antigravity
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    /**
     * Kiểm tra sự tồn tại của số điện thoại trong hệ thống.
     *
     * @param phone số điện thoại cần kiểm tra
     * @return true nếu số điện thoại đã tồn tại, ngược lại false
     */
    boolean existsByPhone(String phone);

    /**
     * Kiểm tra sự tồn tại của email trong hệ thống.
     *
     * @param email email cần kiểm tra
     * @return true nếu email đã tồn tại, ngược lại false
     */
    boolean existsByEmail(String email);

    /**
     * Kiểm tra sự tồn tại của số CCCD trong hệ thống.
     *
     * @param citizenId số CCCD cần kiểm tra
     * @return true nếu số CCCD đã tồn tại, ngược lại false
     */
    boolean existsByCitizenId(String citizenId);

    /**
     * Kiểm tra sự tồn tại của số tài khoản ngân hàng trong hệ thống.
     * Dùng để đảm bảo số tài khoản sinh ngẫu nhiên không bị trùng lặp.
     *
     * @param accountNumber số tài khoản cần kiểm tra
     * @return true nếu số tài khoản đã tồn tại, ngược lại false
     */
    boolean existsByAccountNumber(String accountNumber);
}
