package tech.kdigital.inventoryback.service.state;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.kdigital.inventoryback.domain.master.Item;
import tech.kdigital.inventoryback.domain.master.ItemRepository;
import tech.kdigital.inventoryback.domain.state.Warehouse;
import tech.kdigital.inventoryback.domain.state.WarehouseRepository;
import tech.kdigital.inventoryback.dto.state.WarehouseDto;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class WarehouseService {
    private final WarehouseRepository warehouseRepository;
    private final ItemRepository itemRepository;

    @Transactional(readOnly = true)
    public List<WarehouseDto> findAll() {
        return warehouseRepository.findAll().stream()
                .map(WarehouseDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public WarehouseDto findById(Long id) {
        return warehouseRepository.findById(id)
                .map(WarehouseDto::fromEntity)
                .orElseThrow(() -> new IllegalArgumentException("Warehouse not found"));
    }

    public WarehouseDto create(WarehouseDto dto) {
        Item item = itemRepository.findByIdAndDeletedFalse(dto.getItemId())
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        Warehouse warehouse = Warehouse.builder()
                .item(item)
                .isFactoryWarehouse(dto.isFactoryWarehouse())
                .currentQuantity(dto.getCurrentQuantity())
                .build();

        return WarehouseDto.fromEntity(warehouseRepository.save(warehouse));
    }

    // Automatically called when Item is created
    public void createFactoryWarehouse(Long itemId) {
        Item item = itemRepository.findByIdAndDeletedFalse(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Item not found with id: " + itemId));

        Warehouse warehouse = Warehouse.builder()
                .item(item)
                .isFactoryWarehouse(true) // Factory Warehouse
                .currentQuantity(java.math.BigDecimal.ZERO)
                .build();
        warehouseRepository.save(warehouse);
    }

    public void deleteByItemId(Long itemId) {
        warehouseRepository.deleteByItemId(itemId);
    }
}
