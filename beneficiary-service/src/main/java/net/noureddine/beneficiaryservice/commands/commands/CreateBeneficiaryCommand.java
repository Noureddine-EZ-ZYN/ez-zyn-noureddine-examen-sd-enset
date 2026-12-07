package net.noureddine.beneficiaryservice.commands.commands;

import net.noureddine.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateBeneficiaryCommand(

        @TargetAggregateIdentifier
        String id,

        String firstName,
        String lastName,
        String rib,
        PersonType personType

) {}