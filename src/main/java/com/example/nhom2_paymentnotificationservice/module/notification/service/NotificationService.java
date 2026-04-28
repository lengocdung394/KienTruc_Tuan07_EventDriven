package com.example.nhom2_paymentnotificationservice.module.notification.service;

import com.example.nhom2_paymentnotificationservice.config.RabbitConfig;
import com.example.nhom2_paymentnotificationservice.module.payment.dto.BookingEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @RabbitListener(queues = RabbitConfig.PAYMENT_COMPLETED_Q)
    public void sendNotification(BookingEvent booking) {
        // 2. Output theo yêu cầu
        System.out.println("========================================");
        System.out.println("NOTI: Booking #" + booking.getId() + " thành công!");

        // Gọi API hoặc Log
        logToSystem(booking);
        System.out.println("========================================");
    }

    private void logToSystem(BookingEvent booking) {
        System.out.println("LOG: User " + booking.getUserId() + " đã đặt đơn #" + booking.getId() + " thành công");
    }
}
