package com.yaksh.inventoryservice.event;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCreatedEvent {
    private Long orderId;
    private String customerEmail;
    private String productId;
    private int quantity;
    private double amount;
}