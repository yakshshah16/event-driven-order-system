package com.yaksh.orderservice.service;

import com.yaksh.orderservice.dto.CreateOrderRequest;
import com.yaksh.orderservice.entity.Order;
import com.yaksh.orderservice.event.OrderCreatedEvent;
import com.yaksh.orderservice.kafka.OrderEventProducer;
import com.yaksh.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventProducer producer;

    public Order createOrder(CreateOrderRequest request) {
        Order order = Order.builder()
                .customerEmail(request.getCustomerEmail())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .amount(request.getAmount())
                .status("ORDER_CREATED")
                .createdAt(LocalDateTime.now())
                .build();

        Order saved = orderRepository.save(order);

        OrderCreatedEvent event = OrderCreatedEvent.builder()
                .orderId(saved.getId())
                .customerEmail(saved.getCustomerEmail())
                .productId(saved.getProductId())
                .quantity(saved.getQuantity())
                .amount(saved.getAmount())
                .build();

        producer.publish(event);

        return saved;
    }
}