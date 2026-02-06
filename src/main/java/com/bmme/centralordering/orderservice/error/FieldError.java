package com.bmme.centralordering.orderservice.error;

public record FieldError (
        String field,
        String message
) {
}
