package com.szwedo.trouble_ticket.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class TroubleTicketNotFoundException extends RuntimeException {
    public TroubleTicketNotFoundException(String message) {
        super(message);
    }
}
