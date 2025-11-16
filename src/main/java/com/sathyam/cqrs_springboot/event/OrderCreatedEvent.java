package com.sathyam.cqrs_springboot.event;

import lombok.Value;

@Value
public class OrderCreatedEvent implements DomainEvent {
    String orderId;
    String customerId;
    long amountCents;
}

