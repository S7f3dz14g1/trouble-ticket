package com.szwedo.trouble_ticket.dto;

public record TroubleTicketResult(
        TroubleTicketSummary troubleTicketSummary,
        String id, boolean created) {
}
