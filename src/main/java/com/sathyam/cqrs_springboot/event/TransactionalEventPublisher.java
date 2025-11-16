package com.sathyam.cqrs_springboot.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.ArrayList;
import java.util.List;

/**
 * Publishes DomainEvent after the surrounding transaction successfully commits.
 * Prevents events from being published for rolled-back transactions.
 */
@Component("transactionalEventPublisher")
public class TransactionalEventPublisher implements EventPublisher {

    private final ApplicationEventPublisher springPublisher;

    // thread-safe per-JVM buffer of pending events — we keep short-lived list per transaction registration
    private final ThreadLocal<List<DomainEvent>> pending = ThreadLocal.withInitial(ArrayList::new);

    public TransactionalEventPublisher(ApplicationEventPublisher springPublisher) {
        this.springPublisher = springPublisher;
    }

    @Override
    public void publish(DomainEvent event) {
        if (!TransactionSynchronizationManager.isActualTransactionActive()) {
            // No active tx -> immediate publish
            springPublisher.publishEvent(event);
            return;
        }

        // register synchronization once per transaction
        if (!TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.initSynchronization();
        }

        // Register a synchronization that will publish after commit. Only register once per tx.
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            private boolean registered = false;
            @Override
            public void afterCommit() {
                List<DomainEvent> list = pending.get();
                try {
                    for (DomainEvent e : list) {
                        springPublisher.publishEvent(e);
                    }
                } finally {
                    list.clear();
                }
            }

            @Override
            public void afterCompletion(int status) {
                // cleanup regardless of commit/rollback
                pending.get().clear();
                pending.remove();
            }
        });

        // add to pending list for this thread/tx
        pending.get().add(event);
    }
}
