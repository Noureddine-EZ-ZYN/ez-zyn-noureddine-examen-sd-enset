package net.noureddine.beneficiaryservice.commands.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import net.noureddine.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.noureddine.beneficiaryservice.commands.controllers.dtos.CreateBeneficiaryRequest;

import org.axonframework.commandhandling.gateway.CommandGateway;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public ResponseEntity<String> createBeneficiary(
            @Valid @RequestBody CreateBeneficiaryRequest request) {

        String beneficiaryId = UUID.randomUUID().toString();

        CreateBeneficiaryCommand command =
                new CreateBeneficiaryCommand(
                        beneficiaryId,
                        request.firstName(),
                        request.lastName(),
                        request.rib(),
                        request.personType()
                );

        commandGateway.sendAndWait(command);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(beneficiaryId);
    }
}