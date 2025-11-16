package com.sathyam.cqrs_springboot.command;

import lombok.Value;

@Value
public class CreateOrderCommand implements Command {
    String orderId;
    String customerId;
    long amountCents;
}