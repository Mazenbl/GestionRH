package com.test.firstdemo.Validators;

import com.test.firstdemo.Validators.ValidDates;
import com.test.firstdemo.dtos.CreateEmployeRequest;
import com.test.firstdemo.dtos.UpdateEmployeRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.LocalDate;

public class ValidDatesValidator implements ConstraintValidator<ValidDates, Object> {
    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        LocalDate dateEmbauche = null;
        LocalDate dateFin = null;

        // Handle CreateEmployeRequest
        if (value instanceof CreateEmployeRequest request) {
            dateEmbauche = request.dateEmbauche();
            dateFin = request.dateFin();
        }
        // Handle UpdateEmployeRequest
        else if (value instanceof UpdateEmployeRequest request) {
            dateEmbauche = request.dateEmbauche();
            dateFin = request.dateFin();
        }

        // Skip validation if either date is null
        if (dateEmbauche == null || dateFin == null) {
            return true;
        }

        // Validate dateFin is after dateEmbauche
        return dateFin.isAfter(dateEmbauche);
    }
}