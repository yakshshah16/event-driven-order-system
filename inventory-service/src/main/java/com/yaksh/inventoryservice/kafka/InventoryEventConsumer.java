package com.yaksh.inventoryservice.kafka;

import com.yaksh.inventoryservice.event.InventoryReservedEvent;
import com.yaksh.inventoryservice.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryEventConsumer {

    private final InventoryEventProducer producer;

    @KafkaListener(
            topics = "order.created",
            groupId = "inventory-service",
            properties = {
                    "spring.json.value.default.type=com.yaksh.inventoryservice.event.OrderCreatedEvent"
            }
    )
    public void consume(OrderCreatedEvent event) {
        System.out.println("Inventory Service received order: " + event.getOrderId());

        InventoryReservedEvent reservedEvent = InventoryReservedEvent.builder()
                .orderId(event.getOrderId())
                .customerEmail(event.getCustomerEmail())
                .productId(event.getProductId())
                .quantity(event.getQuantity())
                .amount(event.getAmount())
                .reserved(true)
                .build();

        producer.publish(reservedEvent);
    }
}