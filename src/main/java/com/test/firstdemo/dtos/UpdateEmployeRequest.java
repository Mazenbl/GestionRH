package com.test.firstdemo.dtos;

import com.test.firstdemo.Validators.AtLeast20YearsOld;
import com.test.firstdemo.Validators.ValidDates;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
@ValidDates
public record UpdateEmployeRequest(
        @NotBlank(message = "Matricule is required")
        @Size(min = 3, max = 50, message = "Matricule must be between 3 and 50 characters")
        String matricule,
        @NotBlank(message = "Nom is required")
        @Size(min = 2, max = 50, message = "Nom must be between 2 and 50 characters")
        String nom,
        @NotBlank(message = "Prénom is required")
        @Size(min = 2, max = 50, message = "Prénom must be between 2 and 50 characters")
        String prenom,
        @NotBlank(message = "Poste is required")
        @Size(min = 2, max = 100, message = "Poste must be between 2 and 100 characters")
        String poste,
        @PastOrPresent(message = "La date de naissance doit être dans le passé ou aujourd'hui")
        @AtLeast20YearsOld
        LocalDate dateNaissance,
        @NotBlank(message = "Nom is required")
        String lieuNaissance,
        @Size(max = 8, message = "Numéro CIN must have 8 characters")
        String numeroCin,
        LocalDate dateEmbauche,
        LocalDate dateFin,
        String nomAr,
        String prenomAr,
        String posteAr,
        String lieuNaissanceAr
) {}
