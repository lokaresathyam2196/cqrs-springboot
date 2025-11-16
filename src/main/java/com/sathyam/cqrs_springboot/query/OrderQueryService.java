package com.sathyam.cqrs_springboot.query;

import com.sathyam.cqrs_springboot.dao.OrderViewRepository;
import com.sathyam.cqrs_springboot.projection.OrderView;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderQueryService implements QueryService {


    private final OrderViewRepository viewRepo;


    public OrderQueryService(OrderViewRepository viewRepo) {
        this.viewRepo = viewRepo;
    }


    public Optional<OrderView> findById(String orderId) {
        return viewRepo.findById(orderId);
    }
}
