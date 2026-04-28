package com.example.nhom2_paymentnotificationservice.module.test.controller;

import com.example.nhom2_paymentnotificationservice.config.RabbitConfig;
import com.example.nhom2_paymentnotificationservice.module.payment.dto.BookingEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestEventController {

    private final RabbitTemplate rabbitTemplate;

    @PostMapping("/bookings")
    public ResponseEntity<String> publishBookingEvent(@RequestBody BookingEvent bookingEvent) {
        try {
            rabbitTemplate.convertAndSend(
                    RabbitConfig.EXCHANGE,
                    RabbitConfig.KEY_BOOKING,
                    bookingEvent
            );
            return ResponseEntity.ok("Published booking event with id=" + bookingEvent.getId());
        } catch (Exception e) {
            return ResponseEntity.ok("RabbitMQ chưa chạy, nhưng API vẫn nhận request");
        }
    }
}