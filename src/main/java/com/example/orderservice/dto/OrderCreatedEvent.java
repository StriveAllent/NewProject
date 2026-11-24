package com.example.orderservice.dto;

import java.math.BigDecimal;

public record OrderCreatedEvent(
        String orderId,
        String userId,
        BigDecimal amount,
        String status
) {
}