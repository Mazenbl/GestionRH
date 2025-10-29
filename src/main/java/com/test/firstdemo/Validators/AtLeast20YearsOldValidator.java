package com.test.firstdemo.Validators;

import com.test.firstdemo.Validators.AtLeast20YearsOld;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.LocalDate;

public class AtLeast20YearsOldValidator implements ConstraintValidator<AtLeast20YearsOld, LocalDate> {
    @Override
    public boolean isValid(LocalDate dateNaissance, ConstraintValidatorContext context) {
        if (dateNaissance == null) {
            return true; // Null is valid (optional field)
        }
        LocalDate maxDate = LocalDate.now().minusYears(20);
        return dateNaissance.isBefore(maxDate) || dateNaissance.isEqual(maxDate);
    }
}