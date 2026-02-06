package com.bmme.centralordering.orderservice.domain.event;

public interface DomainEventPublisher {

    void publish(Object event);
}
