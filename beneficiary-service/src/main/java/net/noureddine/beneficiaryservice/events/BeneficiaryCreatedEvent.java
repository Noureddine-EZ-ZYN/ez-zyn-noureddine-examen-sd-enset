package net.noureddine.beneficiaryservice.events;

import net.noureddine.beneficiaryservice.enums.PersonType;

public record BeneficiaryCreatedEvent(
        String id,
        String firstName,
        String lastName,
        String rib,
        PersonType personType
) {}