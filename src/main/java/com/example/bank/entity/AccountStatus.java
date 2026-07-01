package com.example.bank.entity;

/**
 * Định nghĩa các trạng thái của tài khoản ngân hàng.
 * PENDING: Chờ duyệt sau khi đăng ký.
 * ACTIVE: Đã duyệt và đang hoạt động.
 *
 * @author Antigravity
 */
public enum AccountStatus {
    /**
     * Tài khoản đang chờ duyệt
     */
    PENDING,

    /**
     * Tài khoản đã hoạt động
     */
    ACTIVE
}
