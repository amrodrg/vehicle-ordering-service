package com.bmme.centralordering.orderservice.dto;

public record OrderResponse(
        String orderId,
        String status
) {
}
