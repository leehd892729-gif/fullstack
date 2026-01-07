package tech.kdigital.inventoryback.dto.master;

import lombok.*;
import tech.kdigital.inventoryback.domain.master.Partner;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PartnerDto {
    private Long id;
    private String partnerName;
    private String representativeName;
    private String address;
    private boolean isOrderPartner;
    private boolean isPurchasePartner;
    private boolean isOutsourcingPartner;
    private String responsiblePerson;
    private String contact;

    public static PartnerDto fromEntity(Partner partner) {
        return PartnerDto.builder()
                .id(partner.getId())
                .partnerName(partner.getPartnerName())
                .representativeName(partner.getRepresentativeName())
                .address(partner.getAddress())
                .isOrderPartner(partner.isOrderPartner())
                .isPurchasePartner(partner.isPurchasePartner())
                .isOutsourcingPartner(partner.isOutsourcingPartner())
                .responsiblePerson(partner.getResponsiblePerson())
                .contact(partner.getContact())
                .build();
    }

    public Partner toEntity() {
        return Partner.builder()
                .id(this.id)
                .partnerName(this.partnerName)
                .representativeName(this.representativeName)
                .address(this.address)
                .isOrderPartner(this.isOrderPartner)
                .isPurchasePartner(this.isPurchasePartner)
                .isOutsourcingPartner(this.isOutsourcingPartner)
                .responsiblePerson(this.responsiblePerson)
                .contact(this.contact)
                .deleted(false)
                .build();
    }
}
