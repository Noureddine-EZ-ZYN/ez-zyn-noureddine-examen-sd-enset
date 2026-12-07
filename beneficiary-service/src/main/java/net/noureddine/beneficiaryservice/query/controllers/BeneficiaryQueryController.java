package net.noureddine.beneficiaryservice.query.controllers;

import lombok.RequiredArgsConstructor;

import net.noureddine.beneficiaryservice.query.entities.Beneficiary;
import net.noureddine.beneficiaryservice.query.repository.BeneficiaryRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryQueryController {

    private final BeneficiaryRepository repository;

    @GetMapping
    public List<Beneficiary> getAllBeneficiaries() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Beneficiary> getBeneficiaryById(
            @PathVariable String id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
