package com.sathyam.cqrs_springboot.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {
    private String orderId;
    private String customerId;
    private long amountCents;
}
