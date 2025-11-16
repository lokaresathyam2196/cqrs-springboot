package com.sathyam.cqrs_springboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;
import lombok.Getter;

@Entity
@NoArgsConstructor
@Getter
public class Order {
    @Id
    private String id;
    private String customerId;
    private long amountCents;


    public Order(String id, String customerId, long amountCents) {
        this.id = id;
        this.customerId = customerId;
        this.amountCents = amountCents;
    }
}
