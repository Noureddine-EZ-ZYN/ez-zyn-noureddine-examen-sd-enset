
package net.noureddine.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import net.noureddine.transferservice.events.*;
import net.noureddine.transferservice.enums.TransferStatus;
import net.noureddine.transferservice.query.entities.Transfer;
import net.noureddine.transferservice.query.repository.TransferRepository;

import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class TransferQueryHandler {

    private final TransferRepository repository;

    @EventHandler
    public void on(TransferCreatedEvent event) {

        Transfer transfer = new Transfer(
                event.id(),
                event.beneficiaryId(),
                event.sourceRib(),
                event.amount(),
                event.description(),
                event.date(),
                event.type(),
                TransferStatus.PENDING
        );

        repository.save(transfer);

        log.info("Transfer created: {}", event.id());
    }

    @EventHandler
    public void on(TransferExecutedEvent event) {

        repository.findById(event.id()).ifPresent(transfer -> {
            transfer.setStatus(TransferStatus.EXECUTED);
            repository.save(transfer);
        });
    }

    @EventHandler
    public void on(TransferRejectedEvent event) {

        log.warn("Transfer rejected: {} - {}", event.id(), event.reason());
    }

    @EventHandler
    public void on(TransferCanceledEvent event) {

        repository.findById(event.id()).ifPresent(transfer -> {
            transfer.setStatus(TransferStatus.CANCELED);
            repository.save(transfer);
        });
    }
}

