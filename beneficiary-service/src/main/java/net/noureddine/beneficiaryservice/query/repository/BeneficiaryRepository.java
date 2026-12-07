package net.noureddine.beneficiaryservice.query.repository;

import net.noureddine.beneficiaryservice.query.entities.Beneficiary;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository
        extends JpaRepository<Beneficiary, String> {

    boolean existsByRib(String rib);
}