package com.sathyam.cqrs_springboot.event;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Simple Outbox EventPublisher: persists events into an outbox table within the same transaction.
 * An external worker (or scheduled Spring task) should read from outbox and publish to the broker,
 * then mark the outbox row as SENT/FAILED.
 *
 * Note: keep this class focused on creating outbox rows only; outbox polling/publish worker is separate.
 */
@Component("outboxEventPublisher")
public class OutboxEventPublisher implements EventPublisher {

    private final ObjectMapper objectMapper;

    public OutboxEventPublisher(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional
    public void publish(DomainEvent event) {
        try {
            String payload = objectMapper.writeValueAsString(event);
            // TODO Create outbox entity
            // Save to outbox table repo
        } catch (JsonProcessingException ex) {
            throw new RuntimeException("Failed to serialize event for outbox", ex);
        }
    }
}
