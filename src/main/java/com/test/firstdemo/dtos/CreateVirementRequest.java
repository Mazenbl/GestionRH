package com.test.firstdemo.dtos;

import com.test.firstdemo.Validators.ValidRib;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record CreateVirementRequest(

        @NotBlank(message = "Date is required")
        LocalDate date,
        @NotBlank(message = "Beneficaire is required")
        @Pattern(regexp = "^[A-Za-zÀ-ÿ\\s-]+$", message = "Beneficiaire must contain only letters, spaces, or hyphens")
        String beneficaire,
        @NotBlank(message = "Rib is required")
        @ValidRib
        String rib,
        @NotBlank(message = "Montant is required")
        @Positive(message = "Montant must be positive")

        double montant
) {}

