package com.bmme.centralordering.orderservice.domain.event;

import java.time.Instant;

public record OrderCreatedEvent(
        String orderId,
        String modelCode,
        String market,
        Instant occurredAt
) {
}
