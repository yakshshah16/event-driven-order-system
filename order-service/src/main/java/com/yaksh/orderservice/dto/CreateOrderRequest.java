package com.yaksh.orderservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateOrderRequest {

    @NotBlank
    private String customerEmail;

    @NotBlank
    private String productId;

    @Min(1)
    private int quantity;

    @Min(1)
    private double amount;
}