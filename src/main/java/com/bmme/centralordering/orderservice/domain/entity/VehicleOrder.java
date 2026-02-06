package com.bmme.centralordering.orderservice.domain.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "vehicle_orders")
public class VehicleOrder {

    @Id
    private  String orderId;

    @Column(nullable = false)
    private String modelCode;

    @Column(nullable = false)
    private String market;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(nullable = false)
    private Instant createdAt;

    protected VehicleOrder() {}

    public VehicleOrder(
            String orderId,
            String modelCode,
            String market
    ){
        this.orderId = orderId;
        this.modelCode = modelCode;
        this.market = market;
        this.status = OrderStatus.CREATED;
        this.createdAt = Instant.now();
    }

    public String getOrderId() {
        return orderId;
    }

    public String getModelCode() {
        return modelCode;
    }

    public String getMarket() {
        return market;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
