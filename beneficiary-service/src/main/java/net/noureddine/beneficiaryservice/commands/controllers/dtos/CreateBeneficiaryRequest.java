package net.noureddine.beneficiaryservice.commands.controllers.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import net.noureddine.beneficiaryservice.enums.PersonType;

public record CreateBeneficiaryRequest(

        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @NotBlank(message = "RIB is required")
        @Pattern(
                regexp = "\\d{24}",
                message = "RIB must contain exactly 24 digits"
        )
        String rib,

        @NotNull(message = "Person type is required")
        PersonType personType

) {}