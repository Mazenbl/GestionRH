package com.test.firstdemo.dtos;

import com.test.firstdemo.entity.Employer;

import java.time.LocalDate;

public record EmployerResponse(
        Long id,
        String matricule,
        String nom,
        String prenom,
        String poste,
        LocalDate dateNaissance,
        String lieuNaissance,
        String numeroCin,
        LocalDate dateEmbauche,
        LocalDate dateFin,
        String nomAr,
        String prenomAr,
        String posteAr,
        String lieuNaissanceAr

) {
    public static EmployerResponse fromEntity(Employer employer) {
        return new EmployerResponse(
                employer.getId(),
                employer.getMatricule(),
                employer.getNom(),
                employer.getPrenom(),
                employer.getPoste(),
                employer.getDateNaissance(),
                employer.getLieuNaissance(),
                employer.getNumeroCin(),
                employer.getDateEmbauche(),
                employer.getDateFin(),
                employer.getNomAr(),
                employer.getPrenomAr(),
                employer.getPosteAr(),
                employer.getLieuNaissanceAr()
        );
    }
}
