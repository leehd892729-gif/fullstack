package tech.kdigital.inventoryback.web.state;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.kdigital.inventoryback.dto.state.ItemCompositionDto;
import tech.kdigital.inventoryback.service.state.ItemCompositionService;

import java.util.List;

@RestController
@RequestMapping("/api/item-compositions")
@RequiredArgsConstructor
public class ItemCompositionController {
    private final ItemCompositionService itemCompositionService;

    // Get BOM by Parent Item
    @GetMapping("/by-parent/{parentItemId}")
    public List<ItemCompositionDto> findByParentItem(@PathVariable Long parentItemId) {
        return itemCompositionService.findByParentItem(parentItemId);
    }

    @PostMapping
    public ItemCompositionDto create(@RequestBody ItemCompositionDto dto) {
        return itemCompositionService.create(dto);
    }

    @GetMapping("/{id}")
    public ItemCompositionDto findById(@PathVariable Long id) {
        return itemCompositionService.findById(id);
    }

    @PutMapping("/{id}")
    public ItemCompositionDto update(@PathVariable Long id, @RequestBody ItemCompositionDto dto) {
        return itemCompositionService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        itemCompositionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
