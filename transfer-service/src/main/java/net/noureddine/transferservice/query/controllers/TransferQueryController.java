
package net.noureddine.transferservice.query.controllers;

import lombok.RequiredArgsConstructor;

import net.noureddine.transferservice.query.entities.Transfer;
import net.noureddine.transferservice.query.repository.TransferRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferQueryController {

    private final TransferRepository repository;

    @GetMapping
    public List<Transfer> getAllTransfers() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Transfer getTransferById(@PathVariable String id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Virement introuvable"));
    }
}
