package com.test.firstdemo.Validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = AtLeast20YearsOldValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface AtLeast20YearsOld {
    String message() default "La date de naissance doit être au moins 20 ans avant aujourd'hui";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}