package com.test.firstdemo.Validators;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = RibValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidRib {
    String message() default "Invalid RIB: must be 22 digits, numeric only";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
