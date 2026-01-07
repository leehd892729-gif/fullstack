package tech.kdigital.inventoryback.domain.state;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "warehouse")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private tech.kdigital.inventoryback.domain.master.Item item;

    @Column(name = "is_factory_warehouse", nullable = false)
    private boolean isFactoryWarehouse;

    @Builder.Default
    @Column(name = "current_quantity", nullable = false)
    private BigDecimal currentQuantity = BigDecimal.ZERO;
}
