package com.test.firstdemo.Validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = ValidDatesValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDates {
    String message() default "La date de fin doit être postérieure à la date d'embauche";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}