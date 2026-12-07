
package net.noureddine.transferservice.events;

import net.noureddine.transferservice.enums.TransferType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransferCreatedEvent(
        String id,
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        LocalDateTime date,
        TransferType type
) {}
