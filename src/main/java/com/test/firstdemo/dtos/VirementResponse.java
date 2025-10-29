package com.test.firstdemo.dtos;

import com.test.firstdemo.entity.Virement;

import java.time.LocalDate;

public record VirementResponse(
        long id,
        LocalDate date,
        String beneficaire,
        String rib,
        double montant

) {
    public static VirementResponse fromEntity(Virement virement){
        return new VirementResponse(
                virement.getId(),
                virement.getDate(),
                virement.getBeneficaire(),
                virement.getRib(),
                virement.getMontant()
        );
    }
}
