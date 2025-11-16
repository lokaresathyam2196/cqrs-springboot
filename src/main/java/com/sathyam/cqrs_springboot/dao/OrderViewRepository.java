package com.sathyam.cqrs_springboot.dao;

import com.sathyam.cqrs_springboot.projection.OrderView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderViewRepository extends JpaRepository<OrderView, String> {}
