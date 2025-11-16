package com.sathyam.cqrs_springboot.controller;

import com.sathyam.cqrs_springboot.command.CommandBus;
import com.sathyam.cqrs_springboot.command.CreateOrderCommand;
import com.sathyam.cqrs_springboot.dto.CreateOrderRequest;
import com.sathyam.cqrs_springboot.dto.OrderResponse;
import com.sathyam.cqrs_springboot.query.OrderQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {


    private final CommandBus commandBus;
    private final OrderQueryService queryService;


    public OrderController(CommandBus commandBus, OrderQueryService queryService) {
        this.commandBus = commandBus;
        this.queryService = queryService;
    }


    @PostMapping
    public ResponseEntity<Void> create(@RequestBody CreateOrderRequest req) {
        commandBus.dispatch(new CreateOrderCommand(req.getOrderId(), req.getCustomerId(), req.getAmountCents()));
        return ResponseEntity.accepted().build();
    }


    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> get(@PathVariable("id") String id) {
        return queryService.findById(id)
                .map(v -> new OrderResponse(v.getId(), v.getCustomerId(), v.getAmountCents(), v.getStatus()))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}