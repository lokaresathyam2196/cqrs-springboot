package com.sathyam.cqrs_springboot.event;

public interface EventPublisher {
    void publish(DomainEvent event);
}
