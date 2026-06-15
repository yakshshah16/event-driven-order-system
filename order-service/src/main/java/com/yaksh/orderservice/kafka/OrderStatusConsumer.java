package com.yaksh.orderservice.kafka;

import com.yaksh.orderservice.event.InventoryReservedEvent;
import com.yaksh.orderservice.event.PaymentCompletedEvent;
import com.yaksh.orderservice.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderStatusConsumer {

    private final OrderRepository orderRepository;

    public OrderStatusConsumer(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @KafkaListener(
            topics = "inventory.reserved",
            groupId = "order-service-inventory",
            properties = {
                    "spring.json.value.default.type=com.yaksh.orderservice.event.InventoryReservedEvent"
            }
    )
    public void handleInventoryReserved(InventoryReservedEvent event) {
        orderRepository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus("INVENTORY_RESERVED");
            orderRepository.save(order);
            System.out.println("Order status updated to INVENTORY_RESERVED for order " + event.getOrderId());
        });
    }

    @KafkaListener(
            topics = "payment.completed",
            groupId = "order-service-payment",
            properties = {
                    "spring.json.value.default.type=com.yaksh.orderservice.event.PaymentCompletedEvent"
            }
    )
    public void handlePaymentCompleted(PaymentCompletedEvent event) {
        orderRepository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus("PAYMENT_COMPLETED");
            orderRepository.save(order);
            System.out.println("Order status updated to PAYMENT_COMPLETED for order " + event.getOrderId());
        });
    }
}