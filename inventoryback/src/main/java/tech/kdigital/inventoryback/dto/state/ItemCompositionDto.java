package tech.kdigital.inventoryback.dto.state;

import lombok.*;
import tech.kdigital.inventoryback.domain.state.ItemComposition;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemCompositionDto {
    private Long id;
    private Long childItemId;
    private BigDecimal childQuantity;
    private Long parentItemId;
    private BigDecimal parentQuantity;
    private BigDecimal parentRatio;

    public static ItemCompositionDto fromEntity(ItemComposition entity) {
        return ItemCompositionDto.builder()
                .id(entity.getId())
                .childItemId(entity.getChildItem().getId())
                .childQuantity(entity.getChildQuantity())
                .parentItemId(entity.getParentItem().getId())
                .parentQuantity(entity.getParentQuantity())
                .parentRatio(entity.getParentRatio())
                .build();
    }
}
