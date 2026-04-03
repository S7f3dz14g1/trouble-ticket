package com.szwedo.trouble_ticket.controller;

import com.szwedo.trouble_ticket.dto.*;
import com.szwedo.trouble_ticket.service.TroubleTicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("/api/v1/troubleTicket")
@RequiredArgsConstructor
public abstract class TroubleTicketController {

    private final TroubleTicketService service;

    @PostMapping("/")
    ResponseEntity<TroubleTicketSummary> createTroubleTicket(@Valid @RequestBody TroubleTicketCreateRequest request) {

        String tenantId = getTenantId();
        log.info("Received request to create trouble ticket. TenantId={}, payload={}", tenantId, request);
        TroubleTicketResult result = service.createTicket(tenantId, request);
        HttpStatus status = result.created() ? HttpStatus.CREATED : HttpStatus.OK;

        return ResponseEntity.status(status)
                .header("Location", "/trouble-ticket/" + result.id())
                .body(result.troubleTicketSummary());
    }

    @GetMapping("/")
    ResponseEntity<List<TroubleTicketSummary>> listTroubleTickets() {

        String tenantId = getTenantId();
        log.info("Received request to list trouble tickets. TenantId={}", tenantId);

        List<TroubleTicketSummary> tickets = service.listTicketsForTenant(tenantId);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/{id}")
    ResponseEntity<TroubleTicketSummary> getTroubleTicketById(@PathVariable String id) {

        String tenantId = getTenantId();
        log.info("Received request to get trouble ticket by id. TenantId={}, ticketId={}", tenantId, id);
        TroubleTicketSummary ticket = service.getTicketByIdAndTenant(id, tenantId);
        return ResponseEntity.ok(ticket);
    }

    @PatchMapping("/{id}/close")
    ResponseEntity<TroubleTicketSummary> closeTroubleTicket(@PathVariable String id,
                                                            @Valid @RequestBody TroubleTicketCloseStatusRequest request) {

        String tenantId = getTenantId();
        log.info("Received request to close trouble ticket. TenantId={}, ticketId={}, payload={}", tenantId, id, request);
        TroubleTicketSummary ticket = service.closeTicket(id, tenantId, request);
        return ResponseEntity.ok(ticket);
    }

    @PostMapping("/{id}/note")
    ResponseEntity<NoteResponse> addTroubleTicketNote(
            @PathVariable String id,
            @Valid @RequestBody NoteCreateRequest request
    ) {

        String tenantId = getTenantId();
        log.info("Received request to add note to trouble ticket. TenantId={}, ticketId={}, payload={}",
                tenantId, id, request);

        NoteResponse note = service.addNoteToTicket(id, tenantId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(note);
    }

    private String getTenantId() {

        return Objects.requireNonNull(
                SecurityContextHolder.getContext().getAuthentication()
        ).getName();
    }
}
