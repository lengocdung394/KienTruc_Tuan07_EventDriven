package com.example.nhom2_paymentnotificationservice.module.payment.service;

import com.example.nhom2_paymentnotificationservice.module.payment.dto.BookingEvent;
import com.example.nhom2_paymentnotificationservice.config.RabbitConfig;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PaymentService {
    private final RabbitTemplate rabbitTemplate;

    // 1. Listen: Đợi có đơn hàng mới tạo từ Queue "booking.event.created"
    @RabbitListener(queues = RabbitConfig.BOOKING_CREATED_Q)
    public void processPayment(BookingEvent event) {
        System.out.println("[Payment] Nhận đơn #" + event.getId() + ". Đang kiểm tra thanh toán...");

        // 2. Publish: Gửi tín hiệu sang Exchange kèm Routing Key KEY_PAYMENT
        // Gửi qua Exchange để RabbitMQ điều hướng đúng sang queue notification
        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                RabbitConfig.KEY_PAYMENT,
                event
        );

        System.out.println("[Payment] Đã phát sự kiện hoàn tất cho đơn #" + event.getId() + ".");
    }
}