package tech.kdigital.inventoryback.domain.master;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface WorkerRepository extends JpaRepository<Worker, Long> {
    Optional<Worker> findByUserName(String userName);

    Optional<Worker> findByLoginName(String loginName);

    List<Worker> findByDeletedFalse();

    Optional<Worker> findByIdAndDeletedFalse(Long id);

    boolean existsByUserName(String userName);

    boolean existsByLoginName(String loginName);
}
