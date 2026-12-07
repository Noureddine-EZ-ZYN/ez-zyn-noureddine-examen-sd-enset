
package net.noureddine.transferservice.query.repository;

import net.noureddine.transferservice.query.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository
        extends JpaRepository<Transfer, String> {
}
