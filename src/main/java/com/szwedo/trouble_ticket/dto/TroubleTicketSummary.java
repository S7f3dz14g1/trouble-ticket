package com.szwedo.trouble_ticket.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TroubleTicketSummary {

    private String externalId;
    private Long serviceId;
    private String description;
    private TroubleTicketStatus status;
}
