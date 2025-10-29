package com.test.firstdemo.service;

import com.test.firstdemo.dtos.*;
import com.test.firstdemo.entity.Virement;
import com.test.firstdemo.repository.VirementRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

import static org.hibernate.sql.ast.SqlTreeCreationLogger.LOGGER;


@RequiredArgsConstructor
@Slf4j
@Service
public class VirementServiceImp implements IVersementService {
    private static final String DESKTOP_PATH = "C:\\Users\\mouaf\\OneDrive\\Bureau\\badge";
    @Autowired
    private PdfService pdfService;

    @Autowired
    private final VirementRepository virementRepository;

    @Override
    @Transactional(readOnly = true)
    public List<VirementResponse> getAll() {
        return virementRepository.findAll()
                .stream()
                .map(VirementResponse::fromEntity)
                .collect(Collectors.toList());
    }
    @Override
    @Transactional(readOnly = true)
    public VirementResponse getById(Long id) {
        return VirementResponse.fromEntity(findByIdOrThrow(id));
    }
    @Override
    public VirementResponse create(@Valid CreateVirementRequest request) {

        Virement vir =Virement.builder()
                .date(request.date())
                .beneficaire(request.beneficaire())
                .rib(request.rib())
                .montant(request.montant())
                .build();
        Virement saved =virementRepository.save(vir);
        log.info("Virement {} {} crée");
        return VirementResponse.fromEntity(saved);

    }

    @Override
    public VirementResponse update(Long id, @Valid UpdateVirementRequest request) {
        Virement vir = findByIdOrThrow(id);

        vir = vir.toBuilder()
                .date(request.date() != null ? request.date() : vir.getDate())
                .beneficaire(request.beneficaire()!= null ? request.beneficaire() : vir.getBeneficaire())
                .rib(request.rib() != null ? request.rib() : vir.getRib())
                .montant(request.montant() <= 0 ? request.montant() : vir.getMontant())
                .build();


        Virement updated = virementRepository.save(vir);
        log.info("Employé {} mis à jour", updated.getId());
        return VirementResponse.fromEntity(updated);
    }

    @Override
    public void delete(Long id) {
        if (!virementRepository.existsById(id)) {
            throw new EntityNotFoundException("Virement " + id + " introuvable");
        }
        virementRepository.deleteById(id);
        log.info("Virement {} supprimé", id);
    }
    private Virement findByIdOrThrow(Long id) {
        return virementRepository.findById(id)
                .orElseThrow(() -> {
                    LOGGER.warn("Virement with ID {} not found"+ id);
                    return new IllegalArgumentException("Virement with ID " + id + " not found");
                });
    }
    // New method to generate PDF
    @Transactional(readOnly = true)
    public byte[] generateVirementOrder(List<Long> ids) throws Exception {
        LOGGER.info("Generating virement order PDF for IDs: {}"+ ids);
        List<VirementResponse> virementResponses = ids.stream()
                .map(this::findByIdOrThrow)
                .map(VirementResponse::fromEntity)
                .toList();
        return pdfService.generateVirementOrder(virementResponses);
    }



}
