package com.yaksh.paymentservice.kafka;

import com.yaksh.paymentservice.event.InventoryReservedEvent;
import com.yaksh.paymentservice.event.PaymentCompletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentEventConsumer {

    private final PaymentEventProducer producer;

    public PaymentEventConsumer(PaymentEventProducer producer) {
        this.producer = producer;
    }

    @KafkaListener(
            topics = "inventory.reserved",
            groupId = "payment-service",
            properties = {
                    "spring.json.value.default.type=com.yaksh.paymentservice.event.InventoryReservedEvent"
            }
    )
    public void consume(InventoryReservedEvent event) {
        System.out.println("Payment Service received inventory event for order: " + event.getOrderId());

        PaymentCompletedEvent paymentEvent = PaymentCompletedEvent.builder()
                .orderId(event.getOrderId())
                .customerEmail(event.getCustomerEmail())
                .amount(event.getAmount())
                .paid(true)
                .build();

        producer.publish(paymentEvent);
    }
}