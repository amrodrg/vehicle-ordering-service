package com.bmme.centralordering.orderservice.infrastructure.event;


import com.bmme.centralordering.orderservice.domain.event.DomainEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class InMemoryEventPublisher implements DomainEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(InMemoryEventPublisher.class);

    private final ApplicationEventPublisher springEventPublisher;

    public InMemoryEventPublisher(ApplicationEventPublisher springEventPublisher) {
        this.springEventPublisher = springEventPublisher;
    }

    @Override
    public void publish(Object event) {
        log.info("Event published: {}", event);
        springEventPublisher.publishEvent(event);
    }
}
