package tech.kdigital.inventoryback.web.master;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.kdigital.inventoryback.dto.master.WorkerDto;
import tech.kdigital.inventoryback.service.master.WorkerService;

import java.util.List;

@RestController
@RequestMapping("/api/workers")
@RequiredArgsConstructor
public class WorkerController {
    private final WorkerService workerService;

    @GetMapping
    public ResponseEntity<List<WorkerDto>> findAll(@RequestParam(required = false) String query) {
        if (query != null && !query.isEmpty()) {
            return ResponseEntity.ok(workerService.searchByName(query));
        }
        return ResponseEntity.ok(workerService.findAll());
    }

    @PostMapping
    public ResponseEntity<WorkerDto> create(@RequestBody WorkerDto dto) {
        return ResponseEntity.ok(workerService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkerDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(workerService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkerDto> update(@PathVariable Long id, @RequestBody WorkerDto dto) {
        return ResponseEntity.ok(workerService.update(id, dto));
    }

    @PatchMapping("/{id}/delete")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        workerService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/check-user-name")
    public ResponseEntity<Boolean> checkUserName(@RequestParam String name) {
        return ResponseEntity.ok(workerService.checkUserName(name));
    }

    @GetMapping("/check-login-name")
    public ResponseEntity<Boolean> checkLoginName(@RequestParam String name) {
        return ResponseEntity.ok(workerService.checkLoginName(name));
    }
}
