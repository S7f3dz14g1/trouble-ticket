package com.szwedo.trouble_ticket.validation;

import com.szwedo.trouble_ticket.dto.TroubleTicketCloseStatus;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ClosedStatusValidatorImpl implements ConstraintValidator<ClosedStatusValidator, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        String status = value.toUpperCase();
        return TroubleTicketCloseStatus.isValidStatusName(status) && TroubleTicketCloseStatus.CLOSED.getStatusName().equals(status);
    }
}