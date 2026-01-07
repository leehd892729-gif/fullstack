package tech.kdigital.inventoryback.web.master;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.kdigital.inventoryback.dto.master.PartnerDto;
import tech.kdigital.inventoryback.service.master.PartnerService;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
@RequiredArgsConstructor
public class PartnerController {
    private final PartnerService partnerService;

    @GetMapping
    public ResponseEntity<List<PartnerDto>> findAll(@RequestParam(required = false) String query) {
        if (query != null && !query.isEmpty()) {
            return ResponseEntity.ok(partnerService.searchByName(query));
        }
        return ResponseEntity.ok(partnerService.findAll());
    }

    @PostMapping
    public ResponseEntity<PartnerDto> create(@RequestBody PartnerDto dto) {
        return ResponseEntity.ok(partnerService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartnerDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(partnerService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PartnerDto> update(@PathVariable Long id, @RequestBody PartnerDto dto) {
        return ResponseEntity.ok(partnerService.update(id, dto));
    }

    @PatchMapping("/{id}/delete")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        partnerService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/check-name")
    public ResponseEntity<Boolean> checkName(@RequestParam String name) {
        return ResponseEntity.ok(partnerService.checkName(name));
    }
}
