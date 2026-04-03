package com.szwedo.trouble_ticket.validation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = NewStatusValidatorImpl.class)
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface NewStatusValidator {

    String message() default "Status must be NEW";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
