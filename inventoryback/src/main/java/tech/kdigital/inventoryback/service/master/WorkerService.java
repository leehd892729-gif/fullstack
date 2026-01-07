package tech.kdigital.inventoryback.service.master;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.kdigital.inventoryback.domain.master.Worker;
import tech.kdigital.inventoryback.domain.master.WorkerRepository;
import tech.kdigital.inventoryback.dto.master.WorkerDto;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkerService {
    private final WorkerRepository workerRepository;

    @Transactional(readOnly = true)
    public List<WorkerDto> findAll() {
        return workerRepository.findByDeletedFalse().stream()
                .map(WorkerDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<WorkerDto> searchByName(String query) {
        return workerRepository.findByDeletedFalse().stream()
                .filter(w -> w.getUserName().contains(query))
                .map(WorkerDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public WorkerDto findById(Long id) {
        return workerRepository.findByIdAndDeletedFalse(id)
                .map(WorkerDto::fromEntity)
                .orElseThrow(() -> new IllegalArgumentException("Worker not found"));
    }

    public WorkerDto create(WorkerDto dto) {
        if (workerRepository.existsByUserName(dto.getUserName())) {
            throw new IllegalArgumentException("User name already exists");
        }
        if (dto.isUser() && dto.getLoginName() != null && workerRepository.existsByLoginName(dto.getLoginName())) {
            throw new IllegalArgumentException("Login name already exists");
        }

        Worker worker = dto.toEntity();
        // TODO: Password Encryption (Request 11)
        return WorkerDto.fromEntity(workerRepository.save(worker));
    }

    public WorkerDto update(Long id, WorkerDto dto) {
        Worker worker = workerRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Worker not found"));

        if (!worker.getUserName().equals(dto.getUserName()) &&
                workerRepository.existsByUserName(dto.getUserName())) {
            throw new IllegalArgumentException("User name already exists");
        }
        if (dto.isUser() && dto.getLoginName() != null &&
                !dto.getLoginName().equals(worker.getLoginName()) &&
                workerRepository.existsByLoginName(dto.getLoginName())) {
            throw new IllegalArgumentException("Login name already exists");
        }

        worker.setWorker(dto.isWorker());
        worker.setUser(dto.isUser());
        worker.setUserName(dto.getUserName());
        worker.setLoginName(dto.getLoginName());
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            worker.setPassword(dto.getPassword()); // TODO: Encrypt
        }
        worker.setRole(dto.getRole());

        return WorkerDto.fromEntity(worker);
    }

    public void delete(Long id) {
        Worker worker = workerRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Worker not found"));
        worker.setDeleted(true);
    }

    @Transactional(readOnly = true)
    public boolean checkUserName(String name) {
        return !workerRepository.existsByUserName(name);
    }

    @Transactional(readOnly = true)
    public boolean checkLoginName(String name) {
        return !workerRepository.existsByLoginName(name);
    }
}
