package tech.kdigital.inventoryback.web.state;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tech.kdigital.inventoryback.dto.state.WarehouseDto;
import tech.kdigital.inventoryback.service.state.WarehouseService;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {
    private final WarehouseService warehouseService;

    @GetMapping
    public List<WarehouseDto> findAll() {
        return warehouseService.findAll();
    }

    @GetMapping("/{id}")
    public WarehouseDto findById(@PathVariable Long id) {
        return warehouseService.findById(id);
    }

    // Additional endpoints if needed (usually managed automatically or via specific
    // logic)
}
