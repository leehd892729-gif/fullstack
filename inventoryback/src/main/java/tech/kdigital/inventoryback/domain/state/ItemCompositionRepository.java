package tech.kdigital.inventoryback.domain.state;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItemCompositionRepository extends JpaRepository<ItemComposition, Long> {
    List<ItemComposition> findByParentItemId(Long parentItemId);

    List<ItemComposition> findByChildItemId(Long childItemId);

    void deleteByParentItemId(Long parentItemId);

    void deleteByChildItemId(Long childItemId);
}
