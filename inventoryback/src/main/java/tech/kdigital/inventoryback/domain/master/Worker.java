package tech.kdigital.inventoryback.domain.master;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "worker")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "is_worker")
    private boolean isWorker;

    @Column(name = "is_user")
    private boolean isUser;

    @Column(name = "user_name", nullable = false, unique = true)
    private String userName;

    @Column(name = "login_name", unique = true)
    private String loginName;

    private String password;

    private String role; // "admin", "user"

    @Builder.Default
    @Column(nullable = false)
    private boolean deleted = false;
}
