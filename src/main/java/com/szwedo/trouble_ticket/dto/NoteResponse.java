package com.szwedo.trouble_ticket.dto;

import java.time.LocalDateTime;

public record NoteResponse(String id, String text, LocalDateTime date) {
}
