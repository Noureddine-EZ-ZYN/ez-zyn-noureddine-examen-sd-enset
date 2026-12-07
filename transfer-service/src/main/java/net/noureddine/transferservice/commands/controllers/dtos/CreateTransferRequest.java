
package net.noureddine.transferservice.commands.controllers.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import net.noureddine.transferservice.enums.TransferType;

import java.math.BigDecimal;

public record CreateTransferRequest(

        @NotBlank
        String beneficiaryId,

        @NotBlank
        String sourceRib,

        @NotNull
        @DecimalMin(value = "100.00", inclusive = false,
                message = "Le montant doit être supérieur à 100 DH")
        BigDecimal amount,

        String description,

        @NotNull
        TransferType type
) {}
