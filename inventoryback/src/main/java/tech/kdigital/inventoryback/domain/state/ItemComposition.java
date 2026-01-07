package tech.kdigital.inventoryback.domain.state;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "item_composition")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemComposition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "child_item_id", nullable = false)
    private tech.kdigital.inventoryback.domain.master.Item childItem;

    @Column(name = "child_quantity", nullable = false)
    private BigDecimal childQuantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_item_id", nullable = false)
    private tech.kdigital.inventoryback.domain.master.Item parentItem;

    @Column(name = "parent_quantity", nullable = false)
    private BigDecimal parentQuantity;

    @Column(name = "parent_ratio")
    private BigDecimal parentRatio;
}
