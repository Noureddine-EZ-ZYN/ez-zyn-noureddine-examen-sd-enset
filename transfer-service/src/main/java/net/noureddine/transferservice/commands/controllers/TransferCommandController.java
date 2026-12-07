
package net.noureddine.transferservice.commands.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import net.noureddine.transferservice.commands.commands.CreateTransferCommand;
import net.noureddine.transferservice.commands.commands.ExecuteTransferCommand;
import net.noureddine.transferservice.commands.commands.CancelTransferCommand;
import net.noureddine.transferservice.commands.controllers.dtos.CreateTransferRequest;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public ResponseEntity<String> createTransfer(
            @Valid @RequestBody CreateTransferRequest request) {

        String id = UUID.randomUUID().toString();

        CreateTransferCommand command = new CreateTransferCommand(
                id,
                request.beneficiaryId(),
                request.sourceRib(),
                request.amount(),
                request.description(),
                request.type()
        );

        commandGateway.sendAndWait(command);

        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }

    @PutMapping("/{id}/execute")
    public ResponseEntity<String> executeTransfer(@PathVariable String id) {

        commandGateway.sendAndWait(new ExecuteTransferCommand(id));

        return ResponseEntity.ok("Virement exécuté avec succès");
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<String> cancelTransfer(@PathVariable String id) {

        commandGateway.sendAndWait(new CancelTransferCommand(id));

        return ResponseEntity.ok("Virement annulé avec succès");
    }
}
