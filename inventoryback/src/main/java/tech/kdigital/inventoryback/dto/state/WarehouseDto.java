package tech.kdigital.inventoryback.dto.state;

import lombok.*;
import tech.kdigital.inventoryback.domain.state.Warehouse;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WarehouseDto {
    private Long id;
    private Long itemId;
    private boolean isFactoryWarehouse;
    private BigDecimal currentQuantity;

    public static WarehouseDto fromEntity(Warehouse warehouse) {
        return WarehouseDto.builder()
                .id(warehouse.getId())
                .itemId(warehouse.getItem().getId())
                .isFactoryWarehouse(warehouse.isFactoryWarehouse())
                .currentQuantity(warehouse.getCurrentQuantity())
                .build();
    }
}
