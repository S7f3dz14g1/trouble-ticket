package com.szwedo.trouble_ticket.dto;

import jakarta.validation.constraints.NotBlank;

public record NoteCreateRequest(
        @NotBlank(message = "text cannot be blank") String text) {
}
