package com.szwedo.trouble_ticket.service;

import com.szwedo.trouble_ticket.dao.NoteDao;
import com.szwedo.trouble_ticket.dao.TroubleTicketDao;
import com.szwedo.trouble_ticket.domain.Note;
import com.szwedo.trouble_ticket.domain.TroubleTicket;
import com.szwedo.trouble_ticket.dto.*;
import com.szwedo.trouble_ticket.exception.TroubleTicketNotFoundException;
import com.szwedo.trouble_ticket.mapper.NoteMapper;
import com.szwedo.trouble_ticket.mapper.TroubleTicketMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TroubleTicketService {

    private final TroubleTicketDao troubleTicketDao;
    private final TroubleTicketMapper ticketMapper;
    private final NoteMapper noteMapper;
    private final NoteDao noteDao;

    public TroubleTicketResult createTicket(String tenantId, TroubleTicketCreateRequest request) {

        Optional<TroubleTicket> entity = troubleTicketDao.findByTenantAndExternalId(tenantId, request.externalId());
        return entity.map(troubleTicket -> new TroubleTicketResult(ticketMapper.map(troubleTicket), troubleTicket.getId(), false)).orElseGet(() -> createNewTicket(tenantId, request));
    }

    private TroubleTicketResult createNewTicket(String tenantId, TroubleTicketCreateRequest request) {

        TroubleTicket troubleTicket = ticketMapper.map(request, tenantId);
        troubleTicket.setStatus(TroubleTicketStatus.ACKNOWLEDGED);

        Note note = new Note();
        note.setText(request.note());
        note.setTicket(troubleTicket);

        troubleTicket.getNotes().add(note);
        troubleTicketDao.createTroubleTicket(troubleTicket);
        TroubleTicketSummary troubleTicketSummary = ticketMapper.map(troubleTicket);
        return new TroubleTicketResult(troubleTicketSummary, troubleTicket.getId(), true);
    }

    public List<TroubleTicketSummary> listTicketsForTenant(String tenantId) {

        List<TroubleTicket> tickets = troubleTicketDao.findAllByTenantId(tenantId);

        return tickets.stream()
                .map(ticketMapper::map)
                .toList();
    }

    public TroubleTicketSummary getTicketByIdAndTenant(String id, String tenantId) {

        Optional<TroubleTicket> ticket = troubleTicketDao.findByIdAndTenantId(id, tenantId);

        TroubleTicket troubleTicket = ticket.orElseThrow(() -> new TroubleTicketNotFoundException(
                "TroubleTicket with id " + id + " not found for tenant " + tenantId
        ));
        return ticketMapper.map(troubleTicket);
    }

    public TroubleTicketSummary closeTicket(String id, String tenantId, @Valid TroubleTicketCloseStatusRequest request) {

        TroubleTicket ticket = troubleTicketDao.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new TroubleTicketNotFoundException(
                        "TroubleTicket with id " + id + " not found for tenant " + tenantId
                ));

        ticket.setStatus(TroubleTicketStatus.CLOSED);
        troubleTicketDao.update(ticket);

        return ticketMapper.map(ticket);
    }

    public NoteResponse addNoteToTicket(String id, String tenantId, NoteCreateRequest request) {

        TroubleTicket ticket = troubleTicketDao.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new TroubleTicketNotFoundException("Trouble ticket not found"));

        Note note = noteMapper.map(request, ticket);
        noteDao.createTroubleTicket(note);

        return noteMapper.map(note);
    }
}
