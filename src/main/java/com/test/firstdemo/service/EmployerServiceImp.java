package com.test.firstdemo.service;

import com.test.firstdemo.dtos.CreateEmployeRequest;
import com.test.firstdemo.dtos.EmployerResponse;
import com.test.firstdemo.dtos.UpdateEmployeRequest;
import com.test.firstdemo.entity.Employer;
import com.test.firstdemo.repository.EmployerRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Validated

public class EmployerServiceImp implements IEmployerService {
    @Autowired
    private final EmployerRepository employeRepository;
    @Autowired
    private PdfService pdfService;

    @Override
    public EmployerResponse create(@Valid CreateEmployeRequest request) {
        // Check for matricule uniqueness
        if (employeRepository.existsByMatricule(request.matricule())) {
            throw new IllegalArgumentException("Le matricule " + request.matricule() + " est déjà utilisé");
        }
        Employer emp = Employer.builder()
                .matricule(request.matricule())
                .nom(request.nom())
                .prenom(request.prenom())
                .poste(request.poste())
                .nomAr(request.nomAr())
                .prenomAr(request.prenomAr())
                .posteAr(request.posteAr())
                .dateNaissance(request.dateNaissance())
                .lieuNaissance(request.lieuNaissance())
                .lieuNaissanceAr(request.lieuNaissanceAr())
                .numeroCin(request.numeroCin())
                .dateEmbauche(LocalDate.from(request.dateEmbauche()))
                .dateFin(LocalDate.from(request.dateFin()))
                .build();

        Employer saved = employeRepository.save(emp);
        log.info("Employé {} {} enregistré", emp.getNom(), emp.getPrenom());
        return EmployerResponse.fromEntity(saved);
    }

    @Override
    public EmployerResponse update(Long id, @Valid UpdateEmployeRequest request) {
        Employer emp = findByIdOrThrow(id);
        // Check for matricule uniqueness (exclude the current employee)
        if (request.matricule() != null && !request.matricule().equals(emp.getMatricule())
                && employeRepository.existsByMatricule(request.matricule())) {
            throw new IllegalArgumentException("Le matricule " + request.matricule() + " est déjà utilisé");
        }

        emp = emp.toBuilder()
                .matricule(request.matricule() != null ? request.matricule() : emp.getMatricule())
                .nom(request.nom() != null ? request.nom() : emp.getNom())
                .prenom(request.prenom() != null ? request.prenom() : emp.getPrenom())
                .poste(request.poste() != null ? request.poste() : emp.getPoste())
                .nomAr(request.nomAr() != null ? request.nomAr() : emp.getNomAr())
                .prenomAr(request.prenomAr() != null ? request.prenomAr() : emp.getPrenomAr())
                .posteAr(request.posteAr() != null ? request.posteAr() : emp.getPosteAr())
                .dateNaissance(request.dateNaissance() != null ? request.dateNaissance() : emp.getDateNaissance())
                .lieuNaissance(request.lieuNaissance() != null ? request.lieuNaissance() : emp.getLieuNaissance())
                .lieuNaissanceAr(request.lieuNaissanceAr() != null ? request.lieuNaissanceAr() : emp.getLieuNaissanceAr())
                .numeroCin(request.numeroCin() != null ? request.numeroCin() : emp.getNumeroCin())
                .dateEmbauche(request.dateEmbauche() != null ? request.dateEmbauche() : emp.getDateEmbauche())
                .dateFin(request.dateFin() != null ? request.dateFin() : emp.getDateFin())
                .build();

        Employer updated = employeRepository.save(emp);
        log.info("Employé {} mis à jour", updated.getId());
        return EmployerResponse.fromEntity(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployerResponse getById(Long id) {
        return EmployerResponse.fromEntity(findByIdOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployerResponse> getAll() {
        return employeRepository.findAll()
                .stream()
                .map(EmployerResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new EntityNotFoundException("Employé " + id + " introuvable");
        }
        employeRepository.deleteById(id);
        log.info("Employé {} supprimé", id);
    }
    @Transactional(readOnly = true)
    public byte[] generateSivpContract(Long id) throws IOException, InterruptedException {
        Employer employer = findByIdOrThrow(id);
        return pdfService.generateSivpContract(employer);
    }

    private Employer findByIdOrThrow(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employé " + id + " introuvable"));
    }
}
