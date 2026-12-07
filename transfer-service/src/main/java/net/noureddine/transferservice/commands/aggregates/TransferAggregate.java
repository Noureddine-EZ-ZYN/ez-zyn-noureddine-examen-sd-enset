
package net.noureddine.transferservice.commands.aggregates;

import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import net.noureddine.transferservice.commands.commands.CreateTransferCommand;
import net.noureddine.transferservice.commands.commands.ExecuteTransferCommand;
import net.noureddine.transferservice.commands.commands.CancelTransferCommand;

import net.noureddine.transferservice.events.TransferCreatedEvent;
import net.noureddine.transferservice.events.TransferExecutedEvent;
import net.noureddine.transferservice.events.TransferRejectedEvent;
import net.noureddine.transferservice.events.TransferCanceledEvent;

import net.noureddine.transferservice.enums.TransferStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
public class TransferAggregate {

    @AggregateIdentifier
    private String id;

    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private TransferStatus status;

    // Solde simulé
    private static final BigDecimal BALANCE = new BigDecimal("10000");

    // Création du virement
    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        if (command.amount() == null ||
                command.amount().compareTo(new BigDecimal("100")) <= 0) {
            throw new IllegalArgumentException(
                    "Le montant doit être supérieur à 100 DH"
            );
        }

        if (command.beneficiaryId() == null ||
                command.beneficiaryId().isBlank()) {
            throw new IllegalArgumentException(
                    "Le bénéficiaire est obligatoire"
            );
        }

        if (command.sourceRib() == null ||
                command.sourceRib().isBlank()) {
            throw new IllegalArgumentException(
                    "Le RIB source est obligatoire"
            );
        }

        if (command.amount().compareTo(BALANCE) > 0) {
            apply(new TransferRejectedEvent(
                    command.id(),
                    "Solde insuffisant"
            ));
            return;
        }

        apply(new TransferCreatedEvent(
                command.id(),
                command.beneficiaryId(),
                command.sourceRib(),
                command.amount(),
                command.description(),
                LocalDateTime.now(),
                command.type()
        ));
    }

    // Exécution du virement
    @CommandHandler
    public void handle(ExecuteTransferCommand command) {

        if (status != TransferStatus.PENDING) {
            throw new IllegalStateException(
                    "Seul un virement en attente peut être exécuté"
            );
        }

        apply(new TransferExecutedEvent(id));
    }

    // Annulation du virement
    @CommandHandler
    public void handle(CancelTransferCommand command) {

        if (status != TransferStatus.PENDING) {
            throw new IllegalStateException(
                    "Seul un virement en attente peut être annulé"
            );
        }

        apply(new TransferCanceledEvent(id));
    }

    // Event Sourcing Handlers

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.id();
        this.beneficiaryId = event.beneficiaryId();
        this.sourceRib = event.sourceRib();
        this.amount = event.amount();
        this.status = TransferStatus.PENDING;
    }

    @EventSourcingHandler
    public void on(TransferExecutedEvent event) {
        this.status = TransferStatus.EXECUTED;
    }

    @EventSourcingHandler
    public void on(TransferRejectedEvent event) {
        this.id = event.id();
        this.status = TransferStatus.REJECTED;
    }

    @EventSourcingHandler
    public void on(TransferCanceledEvent event) {
        this.status = TransferStatus.CANCELED;
    }
}
