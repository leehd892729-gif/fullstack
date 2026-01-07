package tech.kdigital.inventoryback.domain.master;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "item_name", nullable = false, unique = true)
    private String itemName;

    private String unit;

    private String specification;

    @Column(name = "order_quantity_interval")
    private BigDecimal orderQuantityInterval;

    @Column(name = "is_sell_item")
    private boolean isSellItem;

    @Column(name = "is_purchase_item")
    private boolean isPurchaseItem;

    @Column(name = "is_factory_item")
    private boolean isFactoryItem;

    @Column(name = "is_outsourcing_item")
    private boolean isOutsourcingItem;

    @Column(name = "is_raw_material")
    private boolean isRawMaterial;

    @Column(name = "order_unit_price")
    private BigDecimal orderUnitPrice;

    @Column(name = "purchase_unit_price")
    private BigDecimal purchaseUnitPrice;

    @Column(name = "outsourcing_unit_price")
    private BigDecimal outsourcingUnitPrice;

    @Column(name = "safe_stock_quantity")
    private BigDecimal safeStockQuantity;

    @Builder.Default
    @Column(nullable = false)
    private boolean deleted = false;
}
