package com.example.bank.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Entity đại diện cho bảng tài khoản trong cơ sở dữ liệu.
 * Chứa các thông tin cá nhân và thông tin tài khoản ngân hàng của khách hàng.
 *
 * @author Antigravity
 */
@Entity
@Table(name = "accounts")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    /**
     * ID tự tăng, khóa chính của bảng accounts
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Họ và tên đầy đủ của khách hàng
     */
    @Column(name = "full_name", nullable = false)
    private String fullName;

    /**
     * Số điện thoại liên hệ (Duy nhất)
     */
    @Column(name = "phone", nullable = false, unique = true)
    private String phone;

    /**
     * Địa chỉ Email (Duy nhất)
     */
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    /**
     * Số Căn cước công dân - 12 chữ số (Duy nhất)
     */
    @Column(name = "citizen_id", nullable = false, unique = true, length = 12)
    private String citizenId;

    /**
     * Số tài khoản ngân hàng sinh ngẫu nhiên - 10 chữ số (Duy nhất)
     */
    @Column(name = "account_number", nullable = false, unique = true, length = 10)
    private String accountNumber;

    /**
     * Trạng thái tài khoản (PENDING hoặc ACTIVE)
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AccountStatus status;

    /**
     * Thời gian tạo tài khoản
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Tự động khởi tạo thời gian tạo trước khi lưu vào database
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
