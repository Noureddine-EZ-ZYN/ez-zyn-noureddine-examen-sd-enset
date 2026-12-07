package net.noureddine.beneficiaryservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import net.noureddine.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.noureddine.beneficiaryservice.query.entities.Beneficiary;
import net.noureddine.beneficiaryservice.query.repository.BeneficiaryRepository;

import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository repository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        log.info("Handling BeneficiaryCreatedEvent: {}", event.id());

        Beneficiary beneficiary = new Beneficiary(
                event.id(),
                event.firstName(),
                event.lastName(),
                event.rib(),
                event.personType()
        );

        repository.save(beneficiary);

        log.info("Beneficiary projection saved successfully");
    }
}