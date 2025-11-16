package com.sathyam.cqrs_springboot.projection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderView {
    @Id
    private String id;
    private String customerId;
    private long amountCents;
    private String status; // future: Pending/Confirmed/Shipped
}
