package com.szwedo.trouble_ticket.dto;

import com.szwedo.trouble_ticket.validation.NewStatusValidator;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TroubleTicketCreateRequest(
        @NotBlank(message = "externalId cannot be blank")
        String externalId,

        @NotNull(message = "serviceId is required")
        @Min(value = 1, message = "serviceId must be >= 1")
        Long serviceId,

        @NotBlank(message = "description cannot be blank")
        String description,

        @NewStatusValidator
        String status,

        @NotBlank(message = "note cannot be blank")
        String note) {
}
