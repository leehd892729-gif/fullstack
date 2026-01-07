package tech.kdigital.inventoryback.domain.master;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "partner")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Partner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "partner_name", nullable = false, unique = true)
    private String partnerName;

    @Column(name = "representative_name")
    private String representativeName;

    private String address;

    @Column(name = "is_order_partner")
    private boolean isOrderPartner;

    @Column(name = "is_purchase_partner")
    private boolean isPurchasePartner;

    @Column(name = "is_outsourcing_partner")
    private boolean isOutsourcingPartner;

    @Column(name = "responsible_person")
    private String responsiblePerson;

    private String contact;

    @Builder.Default
    @Column(nullable = false)
    private boolean deleted = false;
}
