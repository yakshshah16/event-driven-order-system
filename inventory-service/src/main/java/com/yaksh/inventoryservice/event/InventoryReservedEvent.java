package com.yaksh.inventoryservice.event;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryReservedEvent {
    private Long orderId;
    private String customerEmail;
    private String productId;
    private int quantity;
    private double amount;
    private boolean reserved;
}