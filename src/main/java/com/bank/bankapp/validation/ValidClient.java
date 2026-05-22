package com.bank.bankapp.validation;

import com.bank.bankapp.entity.Client;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ClientValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidClient {

    String message() default "Invalid client data";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}