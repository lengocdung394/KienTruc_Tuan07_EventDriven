package com.example.nhom2_paymentnotificationservice.module.payment.dto;

import java.io.Serializable;

public class BookingEvent implements Serializable {
    // RabbitMQ cần ID này để định danh phiên bản class khi giải mã (Optional nhưng nên có)
    private static final long serialVersionUID = 1L;

    private String id;
    private String userId;

    // BẮT BUỘC: Cần constructor không tham số để Jackson (thư viện JSON) có thể hoạt động
    public BookingEvent() {
    }

    public BookingEvent(String id, String userId) {
        this.id = id;
        this.userId = userId;
    }

    // Getter và Setter (Bắt buộc phải có để Spring đọc được dữ liệu)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
