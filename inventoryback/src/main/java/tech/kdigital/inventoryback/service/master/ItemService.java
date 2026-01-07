package tech.kdigital.inventoryback.service.master;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.kdigital.inventoryback.domain.master.Item;
import tech.kdigital.inventoryback.domain.master.ItemRepository;
import tech.kdigital.inventoryback.dto.master.ItemDto;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ItemService {
    private final ItemRepository itemRepository;
    private final tech.kdigital.inventoryback.service.state.WarehouseService warehouseService;
    private final tech.kdigital.inventoryback.service.state.ItemCompositionService itemCompositionService;

    @Transactional(readOnly = true)
    public List<ItemDto> findAll() {
        return itemRepository.findByDeletedFalse().stream()
                .map(ItemDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ItemDto> searchByName(String query) {
        return itemRepository.findByDeletedFalse().stream()
                .filter(i -> i.getItemName().contains(query))
                .map(ItemDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ItemDto findById(Long id) {
        return itemRepository.findByIdAndDeletedFalse(id)
                .map(ItemDto::fromEntity)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
    }

    public ItemDto create(ItemDto dto) {
        if (itemRepository.existsByItemName(dto.getItemName())) {
            throw new IllegalArgumentException("Item name already exists");
        }
        Item item = dto.toEntity();
        Item savedItem = itemRepository.save(item);

        // Create Factory Warehouse entry (Request 5)
        warehouseService.createFactoryWarehouse(savedItem.getId());

        return ItemDto.fromEntity(savedItem);
    }

    public ItemDto update(Long id, ItemDto dto) {
        Item item = itemRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        if (!item.getItemName().equals(dto.getItemName()) &&
                itemRepository.existsByItemName(dto.getItemName())) {
            throw new IllegalArgumentException("Item name already exists");
        }

        item.setItemName(dto.getItemName());
        item.setUnit(dto.getUnit());
        item.setSpecification(dto.getSpecification());
        item.setOrderQuantityInterval(dto.getOrderQuantityInterval());
        item.setSellItem(dto.isSellItem());
        item.setPurchaseItem(dto.isPurchaseItem());
        item.setFactoryItem(dto.isFactoryItem());
        item.setOutsourcingItem(dto.isOutsourcingItem());
        item.setRawMaterial(dto.isRawMaterial());
        item.setOrderUnitPrice(dto.getOrderUnitPrice());
        item.setPurchaseUnitPrice(dto.getPurchaseUnitPrice());
        item.setOutsourcingUnitPrice(dto.getOutsourcingUnitPrice());
        item.setSafeStockQuantity(dto.getSafeStockQuantity());

        return ItemDto.fromEntity(item);
    }

    public void delete(Long id) {
        Item item = itemRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        item.setDeleted(true);
        // Delete Warehouse entries and ItemComposition entries (Request 5)
        warehouseService.deleteByItemId(id);
        itemCompositionService.deleteByItemId(id);
    }

    @Transactional(readOnly = true)
    public boolean checkName(String name) {
        return !itemRepository.existsByItemName(name);
    }
}
