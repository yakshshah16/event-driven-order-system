package com.yaksh.inventoryservice.kafka;

import com.yaksh.inventoryservice.event.InventoryReservedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryEventProducer {

    private final KafkaTemplate<String, InventoryReservedEvent> kafkaTemplate;

    public void publish(InventoryReservedEvent event) {
        kafkaTemplate.send("inventory.reserved", String.valueOf(event.getOrderId()), event);
    }
}