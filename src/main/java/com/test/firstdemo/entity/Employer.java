package com.test.firstdemo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder(toBuilder = true)
@Getter
@Setter
public class Employer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String nom;
    @Column(nullable = false)
    private String prenom;
    @Column(nullable = false,unique = true)
    private String matricule;
    @Column(nullable = false)
    private String poste;
    @Column(nullable = false)
    private LocalDate dateNaissance;
    @Column(nullable = false)
    private String lieuNaissance;
    @Column(nullable = false)
    private String numeroCin;
    @Column(nullable = false)
    private LocalDate dateEmbauche;
    @Column(nullable = false)
    private LocalDate dateFin;
    // Champs en Arabe
    private String nomAr;
    private String prenomAr;
    private String posteAr;
    private String lieuNaissanceAr;

}
