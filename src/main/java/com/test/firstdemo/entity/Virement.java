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
public class Virement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private LocalDate date;
    @Column(nullable = false)
    private String beneficaire;
    @Column(nullable = false)
    private String rib;
    @Column(nullable = false)
    private double montant ;

}
