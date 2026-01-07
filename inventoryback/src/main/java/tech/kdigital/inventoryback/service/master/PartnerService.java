package tech.kdigital.inventoryback.service.master;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.kdigital.inventoryback.domain.master.Partner;
import tech.kdigital.inventoryback.domain.master.PartnerRepository;
import tech.kdigital.inventoryback.dto.master.PartnerDto;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerService {
    private final PartnerRepository partnerRepository;

    @Transactional(readOnly = true)
    public List<PartnerDto> findAll() {
        return partnerRepository.findByDeletedFalse().stream()
                .map(PartnerDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PartnerDto> searchByName(String query) {
        // Simple search containing query
        return partnerRepository.findByDeletedFalse().stream()
                .filter(p -> p.getPartnerName().contains(query))
                .map(PartnerDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PartnerDto findById(Long id) {
        return partnerRepository.findByIdAndDeletedFalse(id)
                .map(PartnerDto::fromEntity)
                .orElseThrow(() -> new IllegalArgumentException("Partner not found"));
    }

    public PartnerDto create(PartnerDto dto) {
        if (partnerRepository.existsByPartnerName(dto.getPartnerName())) {
            throw new IllegalArgumentException("Partner name already exists");
        }
        Partner partner = dto.toEntity();
        return PartnerDto.fromEntity(partnerRepository.save(partner));
    }

    public PartnerDto update(Long id, PartnerDto dto) {
        Partner partner = partnerRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Partner not found"));

        if (!partner.getPartnerName().equals(dto.getPartnerName()) &&
                partnerRepository.existsByPartnerName(dto.getPartnerName())) {
            throw new IllegalArgumentException("Partner name already exists");
        }

        partner.setPartnerName(dto.getPartnerName());
        partner.setRepresentativeName(dto.getRepresentativeName());
        partner.setAddress(dto.getAddress());
        partner.setOrderPartner(dto.isOrderPartner());
        partner.setPurchasePartner(dto.isPurchasePartner());
        partner.setOutsourcingPartner(dto.isOutsourcingPartner());
        partner.setResponsiblePerson(dto.getResponsiblePerson());
        partner.setContact(dto.getContact());

        return PartnerDto.fromEntity(partner);
    }

    public void delete(Long id) {
        Partner partner = partnerRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Partner not found"));
        partner.setDeleted(true);
    }

    @Transactional(readOnly = true)
    public boolean checkName(String name) {
        return !partnerRepository.existsByPartnerName(name);
    }
}
