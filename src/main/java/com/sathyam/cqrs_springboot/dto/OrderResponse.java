package com.sathyam.cqrs_springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponse {
    private String id;
    private String customerId;
    private long amountCents;
    private String status;
}
