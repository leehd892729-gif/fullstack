package tech.kdigital.inventoryback.domain.state;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
    List<Warehouse> findByItemId(Long itemId);

    Optional<Warehouse> findByItemIdAndIsFactoryWarehouse(Long itemId, boolean isFactoryWarehouse);

    void deleteByItemId(Long itemId);
}
