package com.bmme.centralordering.orderservice.domain.service;

import com.bmme.centralordering.orderservice.domain.event.DomainEventPublisher;
import com.bmme.centralordering.orderservice.domain.event.OrderCreatedEvent;
import com.bmme.centralordering.orderservice.dto.CreateOrderRequest;
import com.bmme.centralordering.orderservice.dto.OrderResponse;
import com.bmme.centralordering.orderservice.domain.entity.VehicleOrder;
import com.bmme.centralordering.orderservice.error.OrderAlreadyExistsException;
import com.bmme.centralordering.orderservice.domain.repository.VehicleOrderRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class OrderService {

    private final VehicleOrderRepository repository;
    private final DomainEventPublisher eventPublisher;

    public OrderService(VehicleOrderRepository repository, DomainEventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    public OrderResponse createOrder(CreateOrderRequest request) {

        if (repository.existsById(request.orderId())) {
            throw new OrderAlreadyExistsException(request.orderId());
        }

        VehicleOrder order = new VehicleOrder(
                request.orderId(),
                request.modelCode(),
                request.market()
        );

        VehicleOrder savedOrder = repository.save(order);

        eventPublisher.publish(new OrderCreatedEvent(
                savedOrder.getOrderId(),
                savedOrder.getModelCode(),
                savedOrder.getMarket(),
                Instant.now()
        ));

        return new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getStatus().name()
        );
    }
}
