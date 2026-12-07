package net.noureddine.beneficiaryservice.query.entities;

import jakarta.persistence.*;

import lombok.*;

import net.noureddine.beneficiaryservice.enums.PersonType;

@Entity
@Table(name = "beneficiaries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Beneficiary {

    @Id
    private String id;

    private String firstName;

    private String lastName;

    @Column(unique = true, nullable = false)
    private String rib;

    @Enumerated(EnumType.STRING)
    private PersonType personType;
}