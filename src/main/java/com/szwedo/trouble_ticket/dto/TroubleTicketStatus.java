package com.szwedo.trouble_ticket.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TroubleTicketStatus {

    NEW("NEW"),
    ACKNOWLEDGED("ACKNOWLEDGED"),
    INPROGRESS("INPROGRESS"),
    RESOLVED("RESOLVED"),
    CLOSED("CLOSED"),
    REJECTED("REJECTED");

    private final String statusName;
}
