package net.noureddine.beneficiaryservice.commands.aggregates;

import lombok.NoArgsConstructor;

import net.noureddine.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.noureddine.beneficiaryservice.events.BeneficiaryCreatedEvent;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    private String firstName;
    private String lastName;
    private String rib;

    // Constructeur qui traite la commande de création
    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        // Vérification des règles métier
        if (command.id() == null || command.id().isBlank()) {
            throw new IllegalArgumentException(
                    "Beneficiary ID is required"
            );
        }

        if (command.firstName() == null || command.firstName().isBlank()) {
            throw new IllegalArgumentException(
                    "First name is required"
            );
        }

        if (command.lastName() == null || command.lastName().isBlank()) {
            throw new IllegalArgumentException(
                    "Last name is required"
            );
        }

        if (command.personType() == null) {
            throw new IllegalArgumentException(
                    "Person type is required"
            );
        }

        if (!validateRibWithExternalService(command.rib())) {
            throw new IllegalArgumentException(
                    "Invalid RIB"
            );
        }

        // Publication de l'événement
        apply(new BeneficiaryCreatedEvent(
                command.id(),
                command.firstName(),
                command.lastName(),
                command.rib(),
                command.personType()
        ));
    }

    // Simulation de l'appel au service REST de validation du RIB
    private boolean validateRibWithExternalService(String rib) {

        // Simulation : RIB marocain composé de 24 chiffres
        return rib != null && rib.matches("\\d{24}");
    }

    // Reconstruction de l'état de l'agrégat depuis l'événement
    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {

        this.id = event.id();
        this.firstName = event.firstName();
        this.lastName = event.lastName();
        this.rib = event.rib();
    }
}