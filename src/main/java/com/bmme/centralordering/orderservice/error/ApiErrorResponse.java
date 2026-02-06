package com.bmme.centralordering.orderservice.error;

import java.time.Instant;
import java.util.List;

public record ApiErrorResponse (
        int status,
        String message,
        Instant timestamp,
        List<FieldError> errors
) {
}
