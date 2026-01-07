package tech.kdigital.inventoryback.service.state;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.kdigital.inventoryback.domain.master.Item;
import tech.kdigital.inventoryback.domain.master.ItemRepository;
import tech.kdigital.inventoryback.domain.state.ItemComposition;
import tech.kdigital.inventoryback.domain.state.ItemCompositionRepository;
import tech.kdigital.inventoryback.domain.state.Warehouse;
import tech.kdigital.inventoryback.domain.state.WarehouseRepository;
import tech.kdigital.inventoryback.dto.state.ItemCompositionDto;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ItemCompositionService {
    private final ItemCompositionRepository itemCompositionRepository;
    private final ItemRepository itemRepository;
    private final WarehouseRepository warehouseRepository;

    @Transactional(readOnly = true)
    public List<ItemCompositionDto> findByParentItem(Long parentItemId) {
        return itemCompositionRepository.findByParentItemId(parentItemId).stream()
                .map(ItemCompositionDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ItemCompositionDto findById(Long id) {
        return itemCompositionRepository.findById(id)
                .map(ItemCompositionDto::fromEntity)
                .orElseThrow(() -> new IllegalArgumentException("ItemComposition not found"));
    }

    public ItemCompositionDto create(ItemCompositionDto dto) {
        Item childItem = itemRepository.findByIdAndDeletedFalse(dto.getChildItemId())
                .orElseThrow(() -> new IllegalArgumentException("Child Item not found"));
        Item parentItem = itemRepository.findByIdAndDeletedFalse(dto.getParentItemId())
                .orElseThrow(() -> new IllegalArgumentException("Parent Item not found"));

        // If parent is Outsourcing Item, ensure Child has Outsourcing Warehouse
        if (parentItem.isOutsourcingItem()) {
            ensureOutsourcingWarehouse(childItem);
        }

        ItemComposition entity = ItemComposition.builder()
                .childItem(childItem)
                .childQuantity(dto.getChildQuantity())
                .parentItem(parentItem)
                .parentQuantity(dto.getParentQuantity())
                .parentRatio(dto.getParentRatio())
                .build();

        return ItemCompositionDto.fromEntity(itemCompositionRepository.save(entity));
    }

    public ItemCompositionDto update(Long id, ItemCompositionDto dto) {
        ItemComposition entity = itemCompositionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ItemComposition not found with id: " + id));

        // Update fields
        entity.setChildQuantity(dto.getChildQuantity());
        entity.setParentQuantity(dto.getParentQuantity());
        entity.setParentRatio(dto.getParentRatio());

        // Check if items changed (though usually these are fixed in an edit dialog, but
        // DTO might carry changes)
        if (!entity.getChildItem().getId().equals(dto.getChildItemId())) {
            Item childItem = itemRepository.findByIdAndDeletedFalse(dto.getChildItemId())
                    .orElseThrow(() -> new IllegalArgumentException("Child Item not found"));
            entity.setChildItem(childItem);

            // Re-check Outsourcing logic if needed
            if (entity.getParentItem().isOutsourcingItem()) {
                ensureOutsourcingWarehouse(childItem);
            }
        }

        if (!entity.getParentItem().getId().equals(dto.getParentItemId())) {
            Item parentItem = itemRepository.findByIdAndDeletedFalse(dto.getParentItemId())
                    .orElseThrow(() -> new IllegalArgumentException("Parent Item not found"));
            entity.setParentItem(parentItem);

            if (parentItem.isOutsourcingItem()) {
                ensureOutsourcingWarehouse(entity.getChildItem());
            }
        }

        return ItemCompositionDto.fromEntity(itemCompositionRepository.save(entity));
    }

    private void ensureOutsourcingWarehouse(Item childItem) {
        warehouseRepository.findByItemIdAndIsFactoryWarehouse(childItem.getId(), false)
                .orElseGet(() -> {
                    Warehouse w = Warehouse.builder()
                            .item(childItem)
                            .isFactoryWarehouse(false)
                            .currentQuantity(java.math.BigDecimal.ZERO)
                            .build();
                    return warehouseRepository.save(w);
                });
    }

    public void delete(Long id) {
        // Simple delete. Cascade effects might depend on business rules, but usually
        // BOM deletion doesn't delete items.
        // It just removes the relationship.
        itemCompositionRepository.deleteById(id);
    }

    public void deleteByItemId(Long itemId) {
        itemCompositionRepository.deleteByParentItemId(itemId);
        itemCompositionRepository.deleteByChildItemId(itemId);
    }
}
