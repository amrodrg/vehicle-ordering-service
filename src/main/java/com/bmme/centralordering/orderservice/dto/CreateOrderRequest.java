package com.bmme.centralordering.orderservice.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateOrderRequest (

        @NotBlank(message = "orderId must not be blank")
        String orderId,

        @NotBlank(message = "modelCode must not be blank")
        String modelCode,

        @NotBlank(message = "market must not be blank")
        String market
) {
}
