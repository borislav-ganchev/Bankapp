package com.bank.bankapp.validation;

import com.bank.bankapp.entity.Client;
import com.bank.bankapp.entity.ClientType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ClientValidator implements ConstraintValidator<ValidClient, Client> {

    @Override
    public boolean isValid(Client client, ConstraintValidatorContext context) {

        if (client == null || client.getType() == null) {
            return true; // let @NotNull handle type if needed
        }

        boolean valid = true;

        context.disableDefaultConstraintViolation();

        if (client.getType() == ClientType.INDIVIDUAL) {

            if (isEmpty(client.getFirstName())) {
                context.buildConstraintViolationWithTemplate("First name is required")
                        .addPropertyNode("firstName")
                        .addConstraintViolation();
                valid = false;
            }

            if (isEmpty(client.getLastName())) {
                context.buildConstraintViolationWithTemplate("Last name is required")
                        .addPropertyNode("lastName")
                        .addConstraintViolation();
                valid = false;
            }

            if (isEmpty(client.getEgn())) {
                context.buildConstraintViolationWithTemplate("EGN is required")
                        .addPropertyNode("egn")
                        .addConstraintViolation();
                valid = false;
            }
        }

        if (client.getType() == ClientType.COMPANY) {

            if (isEmpty(client.getCompanyName())) {
                context.buildConstraintViolationWithTemplate("Company name is required")
                        .addPropertyNode("companyName")
                        .addConstraintViolation();
                valid = false;
            }

            if (isEmpty(client.getOwnerFirstName())) {
                context.buildConstraintViolationWithTemplate("Owner first name is required")
                        .addPropertyNode("ownerFirstName")
                        .addConstraintViolation();
                valid = false;
            }

            if (isEmpty(client.getOwnerLastName())) {
                context.buildConstraintViolationWithTemplate("Owner last name is required")
                        .addPropertyNode("ownerLastName")
                        .addConstraintViolation();
                valid = false;
            }

            if (isEmpty(client.getEik())) {
                context.buildConstraintViolationWithTemplate("EIK is required")
                        .addPropertyNode("eik")
                        .addConstraintViolation();
                valid = false;
            }
        }

        return valid;
    }

    private boolean isEmpty(String value) {
        return value == null || value.isBlank();
    }
}