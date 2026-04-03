package com.szwedo.trouble_ticket.dto;

import com.szwedo.trouble_ticket.validation.ClosedStatusValidator;

public record TroubleTicketCloseStatusRequest(
        @ClosedStatusValidator TroubleTicketCloseStatus status) {
}
