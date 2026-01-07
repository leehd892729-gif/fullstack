package tech.kdigital.inventoryback.dto.master;

import java.math.BigDecimal;
import lombok.*;
import tech.kdigital.inventoryback.domain.master.Item;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemDto {
    private Long id;
    private String itemName;
    private String unit;
    private String specification;
    private BigDecimal orderQuantityInterval;
    private boolean isSellItem;
    private boolean isPurchaseItem;
    private boolean isFactoryItem;
    private boolean isOutsourcingItem;
    private boolean isRawMaterial;
    private BigDecimal orderUnitPrice;
    private BigDecimal purchaseUnitPrice;
    private BigDecimal outsourcingUnitPrice;
    private BigDecimal safeStockQuantity;

    public static ItemDto fromEntity(Item item) {
        return ItemDto.builder()
                .id(item.getId())
                .itemName(item.getItemName())
                .unit(item.getUnit())
                .specification(item.getSpecification())
                .orderQuantityInterval(item.getOrderQuantityInterval())
                .isSellItem(item.isSellItem())
                .isPurchaseItem(item.isPurchaseItem())
                .isFactoryItem(item.isFactoryItem())
                .isOutsourcingItem(item.isOutsourcingItem())
                .isRawMaterial(item.isRawMaterial())
                .orderUnitPrice(item.getOrderUnitPrice())
                .purchaseUnitPrice(item.getPurchaseUnitPrice())
                .outsourcingUnitPrice(item.getOutsourcingUnitPrice())
                .safeStockQuantity(item.getSafeStockQuantity())
                .build();
    }

    public Item toEntity() {
        return Item.builder()
                .id(this.id)
                .itemName(this.itemName)
                .unit(this.unit)
                .specification(this.specification)
                .orderQuantityInterval(this.orderQuantityInterval)
                .isSellItem(this.isSellItem)
                .isPurchaseItem(this.isPurchaseItem)
                .isFactoryItem(this.isFactoryItem)
                .isOutsourcingItem(this.isOutsourcingItem)
                .isRawMaterial(this.isRawMaterial)
                .orderUnitPrice(this.orderUnitPrice)
                .purchaseUnitPrice(this.purchaseUnitPrice)
                .outsourcingUnitPrice(this.outsourcingUnitPrice)
                .safeStockQuantity(this.safeStockQuantity)
                .deleted(false)
                .build();
    }
}
