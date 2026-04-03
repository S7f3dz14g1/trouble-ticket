package com.szwedo.trouble_ticket.validation;

import com.szwedo.trouble_ticket.dto.TroubleTicketCreateStatus;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NewStatusValidatorImpl implements ConstraintValidator<NewStatusValidator, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        String status = value.toUpperCase();
        return TroubleTicketCreateStatus.isValidStatusName(status) && TroubleTicketCreateStatus.NEW.getStatusName().equals(status);
    }
}