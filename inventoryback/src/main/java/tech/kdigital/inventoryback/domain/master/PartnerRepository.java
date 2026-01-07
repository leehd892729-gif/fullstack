package tech.kdigital.inventoryback.domain.master;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface PartnerRepository extends JpaRepository<Partner, Long> {
    Optional<Partner> findByPartnerName(String partnerName);

    List<Partner> findByDeletedFalse();

    Optional<Partner> findByIdAndDeletedFalse(Long id);

    boolean existsByPartnerName(String partnerName);
}
