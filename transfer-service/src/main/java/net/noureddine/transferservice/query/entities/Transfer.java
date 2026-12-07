
package net.noureddine.transferservice.query.entities;

import jakarta.persistence.*;
import lombok.*;

import net.noureddine.transferservice.enums.TransferStatus;
import net.noureddine.transferservice.enums.TransferType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transfers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transfer {

    @Id
    private String id;

    private String beneficiaryId;

    private String sourceRib;

    private BigDecimal amount;

    private String description;

    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private TransferType type;

    @Enumerated(EnumType.STRING)
    private TransferStatus status;
}
