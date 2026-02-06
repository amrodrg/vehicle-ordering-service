package com.bmme.centralordering.orderservice.error;

public class OrderAlreadyExistsException extends RuntimeException{

    public OrderAlreadyExistsException(String orderId) {
        super("Order already exists with id: +" + orderId);
    }
}
