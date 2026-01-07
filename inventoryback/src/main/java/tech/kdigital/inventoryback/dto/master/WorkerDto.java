package tech.kdigital.inventoryback.dto.master;

import lombok.*;
import tech.kdigital.inventoryback.domain.master.Worker;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkerDto {
    private Long id;
    private boolean isWorker;
    private boolean isUser;
    private String userName;
    private String loginName;
    private String password;
    private String role;

    public static WorkerDto fromEntity(Worker worker) {
        return WorkerDto.builder()
                .id(worker.getId())
                .isWorker(worker.isWorker())
                .isUser(worker.isUser())
                .userName(worker.getUserName())
                .loginName(worker.getLoginName())
                // Password usually not returned
                .role(worker.getRole())
                .build();
    }

    public Worker toEntity() {
        return Worker.builder()
                .id(this.id)
                .isWorker(this.isWorker)
                .isUser(this.isUser)
                .userName(this.userName)
                .loginName(this.loginName)
                .password(this.password)
                .role(this.role)
                .deleted(false)
                .build();
    }
}
