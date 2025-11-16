package com.sathyam.cqrs_springboot.dao;

import com.sathyam.cqrs_springboot.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {}