package com.sathyam.cqrs_springboot.command;

import com.sathyam.cqrs_springboot.dao.OrderRepository;
import com.sathyam.cqrs_springboot.entity.Order;
import com.sathyam.cqrs_springboot.event.EventPublisher;
import com.sathyam.cqrs_springboot.event.OrderCreatedEvent;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderCommandHandler implements CommandHandler<CreateOrderCommand> {


    private final OrderRepository writeRepo;
    private final EventPublisher eventPublisher;


    public OrderCommandHandler(OrderRepository writeRepo, @Qualifier("transactionalEventPublisher") EventPublisher eventPublisher) {
        this.writeRepo = writeRepo;
        this.eventPublisher = eventPublisher;
    }


    @Override
    @Transactional
    public void handle(CreateOrderCommand command) {
        if (command.getAmountCents() <= 0) throw new IllegalArgumentException("amount must be > 0");


        Order order = new Order(command.getOrderId(), command.getCustomerId(), command.getAmountCents());
        writeRepo.save(order);


        eventPublisher.publish(new OrderCreatedEvent(order.getId(), order.getCustomerId(), order.getAmountCents()));
    }
}
