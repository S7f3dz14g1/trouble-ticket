package com.szwedo.trouble_ticket.service;

import com.szwedo.trouble_ticket.dao.NoteDao;
import com.szwedo.trouble_ticket.dao.TroubleTicketDao;
import com.szwedo.trouble_ticket.domain.Note;
import com.szwedo.trouble_ticket.domain.TroubleTicket;
import com.szwedo.trouble_ticket.dto.*;
import com.szwedo.trouble_ticket.exception.TroubleTicketNotFoundException;
import com.szwedo.trouble_ticket.mapper.NoteMapper;
import com.szwedo.trouble_ticket.mapper.TroubleTicketMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TroubleTicketServiceTest {


    @Mock
    private TroubleTicketDao troubleTicketDao;

    @Mock
    private TroubleTicketMapper ticketMapper;

    @Mock
    private NoteMapper noteMapper;

    @Mock
    private NoteDao noteDao;

    @InjectMocks
    private TroubleTicketService service;


    @Test
    void shouldReturnExistingTicket_whenExternalIdExists() {
        String tenantId = "tenant1";
        TroubleTicketCreateRequest request = mock(TroubleTicketCreateRequest.class);
        TroubleTicket entity = new TroubleTicket();
        entity.setId("123");

        TroubleTicketSummary summary = mock(TroubleTicketSummary.class);

        when(request.externalId()).thenReturn("ext-1");
        when(troubleTicketDao.findByTenantAndExternalId(tenantId, "ext-1"))
                .thenReturn(Optional.of(entity));
        when(ticketMapper.map(entity)).thenReturn(summary);

        TroubleTicketResult result = service.createTicket(tenantId, request);

        assertThat(result.created()).isFalse();
        assertThat(result.id()).isEqualTo("123");
        assertThat(result.troubleTicketSummary()).isEqualTo(summary);

        verify(troubleTicketDao, never()).createTroubleTicket(any());
    }

    @Test
    void shouldCreateNewTicket_whenExternalIdNotExists() {
        String tenantId = "tenant1";
        TroubleTicketCreateRequest request = mock(TroubleTicketCreateRequest.class);

        TroubleTicket entity = new TroubleTicket();
        entity.setId("123");

        TroubleTicketSummary summary = mock(TroubleTicketSummary.class);

        when(request.externalId()).thenReturn("ext-1");
        when(request.note()).thenReturn("note");
        when(troubleTicketDao.findByTenantAndExternalId(tenantId, "ext-1"))
                .thenReturn(Optional.empty());
        when(ticketMapper.map(request, tenantId)).thenReturn(entity);
        when(ticketMapper.map(entity)).thenReturn(summary);

        TroubleTicketResult result = service.createTicket(tenantId, request);

        assertThat(result.created()).isTrue();
        assertThat(result.id()).isEqualTo("123");

        verify(troubleTicketDao).createTroubleTicket(entity);
        assertThat(entity.getNotes()).hasSize(1);
    }


    @Test
    void shouldReturnMappedTickets() {
        String tenantId = "tenant1";

        TroubleTicket ticket = new TroubleTicket();
        TroubleTicketSummary summary = mock(TroubleTicketSummary.class);

        when(troubleTicketDao.findAllByTenantId(tenantId))
                .thenReturn(List.of(ticket));
        when(ticketMapper.map(ticket)).thenReturn(summary);

        List<TroubleTicketSummary> result = service.listTicketsForTenant(tenantId);

        assertThat(result).containsExactly(summary);
    }


    @Test
    void shouldReturnTicket_whenExists() {
        String tenantId = "tenant1";
        String id = "123";

        TroubleTicket ticket = new TroubleTicket();
        TroubleTicketSummary summary = mock(TroubleTicketSummary.class);

        when(troubleTicketDao.findByIdAndTenantId(id, tenantId))
                .thenReturn(Optional.of(ticket));
        when(ticketMapper.map(ticket)).thenReturn(summary);

        TroubleTicketSummary result = service.getTicketByIdAndTenant(id, tenantId);

        assertThat(result).isEqualTo(summary);
    }

    @Test
    void shouldThrowException_whenTicketNotFound() {
        String tenantId = "tenant1";
        String id = "123";

        when(troubleTicketDao.findByIdAndTenantId(id, tenantId))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getTicketByIdAndTenant(id, tenantId))
                .isInstanceOf(TroubleTicketNotFoundException.class)
                .hasMessageContaining(id);
    }


    @Test
    void shouldCloseTicket_whenExists() {
        String tenantId = "tenant1";
        String id = "123";

        TroubleTicket ticket = new TroubleTicket();
        TroubleTicketSummary summary = mock(TroubleTicketSummary.class);
        TroubleTicketCloseStatusRequest request = mock(TroubleTicketCloseStatusRequest.class);

        when(troubleTicketDao.findByIdAndTenantId(id, tenantId))
                .thenReturn(Optional.of(ticket));
        when(ticketMapper.map(ticket)).thenReturn(summary);

        TroubleTicketSummary result = service.closeTicket(id, tenantId, request);

        assertThat(ticket.getStatus()).isEqualTo(TroubleTicketStatus.CLOSED);
        assertThat(result).isEqualTo(summary);

        verify(troubleTicketDao).update(ticket);
    }

    @Test
    void shouldThrowException_whenClosingNonExistingTicket() {
        when(troubleTicketDao.findByIdAndTenantId(any(), any()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                service.closeTicket("1", "tenant", mock(TroubleTicketCloseStatusRequest.class))
        ).isInstanceOf(TroubleTicketNotFoundException.class);
    }


    @Test
    void shouldAddNoteToTicket() {
        String tenantId = "tenant1";
        String id = "123";

        TroubleTicket ticket = new TroubleTicket();
        Note note = new Note();
        NoteResponse response = mock(NoteResponse.class);
        NoteCreateRequest request = mock(NoteCreateRequest.class);

        when(troubleTicketDao.findByIdAndTenantId(id, tenantId))
                .thenReturn(Optional.of(ticket));
        when(noteMapper.map(request, ticket)).thenReturn(note);
        when(noteMapper.map(note)).thenReturn(response);

        NoteResponse result = service.addNoteToTicket(id, tenantId, request);

        assertThat(result).isEqualTo(response);

        verify(noteDao).createTroubleTicket(note);
    }

    @Test
    void shouldThrowException_whenAddingNoteToNonExistingTicket() {
        when(troubleTicketDao.findByIdAndTenantId(any(), any()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                service.addNoteToTicket("1", "tenant", mock(NoteCreateRequest.class))
        ).isInstanceOf(TroubleTicketNotFoundException.class);
    }
}