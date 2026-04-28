package com.example.nhom2_paymentnotificationservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    // Tên Queue
    public static final String BOOKING_CREATED_Q = "booking.event.created.queue";
    public static final String PAYMENT_COMPLETED_Q = "payment.completed.queue";

    // Tên Exchange
    public static final String EXCHANGE = "movie_topic_exchange";

    // Routing Keys (Dùng để định hướng tin nhắn)
    public static final String KEY_BOOKING = "routing.booking.created";
    public static final String KEY_PAYMENT = "routing.payment.completed";

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }

    @Bean
    public TopicExchange movieExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue bookingQueue() {
        return new Queue(BOOKING_CREATED_Q, true);
    }

    @Bean
    public Queue paymentQueue() {
        return new Queue(PAYMENT_COMPLETED_Q, true);
    }

    // Nối Queue Booking với chìa khóa riêng
    @Bean
    public Binding bindingBooking(Queue bookingQueue, TopicExchange movieExchange) {
        return BindingBuilder.bind(bookingQueue).to(movieExchange).with(KEY_BOOKING);
    }

    // Nối Queue Payment với chìa khóa riêng
    @Bean
    public Binding bindingPayment(Queue paymentQueue, TopicExchange movieExchange) {
        return BindingBuilder.bind(paymentQueue).to(movieExchange).with(KEY_PAYMENT);
    }
}