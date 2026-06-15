package com.yaksh.notificationservice.kafka;

import com.yaksh.notificationservice.event.PaymentCompletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationEventConsumer {

    @KafkaListener(
            topics = "payment.completed",
            groupId = "notification-service",
            properties = {
                    "spring.json.value.default.type=com.yaksh.notificationservice.event.PaymentCompletedEvent"
            }
    )
    public void consume(PaymentCompletedEvent event) {
        System.out.println("Notification sent to " + event.getCustomerEmail()
                + " for order " + event.getOrderId()
                + ". Payment status: " + event.isPaid());
    }
}