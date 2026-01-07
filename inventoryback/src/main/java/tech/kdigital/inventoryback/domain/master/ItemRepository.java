package tech.kdigital.inventoryback.domain.master;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ItemRepository extends JpaRepository<Item, Long> {
    Optional<Item> findByItemName(String itemName);

    List<Item> findByDeletedFalse();

    Optional<Item> findByIdAndDeletedFalse(Long id);

    boolean existsByItemName(String itemName);
}
