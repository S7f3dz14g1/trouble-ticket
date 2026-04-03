package com.szwedo.trouble_ticket.dto;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum TroubleTicketCloseStatus {

    CLOSED("CLOSED");

    private final String statusName;

    public static boolean isValidStatusName(String value) {

        return Arrays.stream(TroubleTicketStatus.values())
                .anyMatch(s -> s.getStatusName().equals(value));
    }
}
