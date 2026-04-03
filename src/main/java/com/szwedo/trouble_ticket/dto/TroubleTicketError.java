package com.szwedo.trouble_ticket.dto;

public record TroubleTicketError(
        String requestId,
        String code,
        String message) {
}
