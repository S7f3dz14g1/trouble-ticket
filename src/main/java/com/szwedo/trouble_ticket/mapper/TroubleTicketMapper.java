package com.szwedo.trouble_ticket.mapper;

import com.szwedo.trouble_ticket.domain.TroubleTicket;
import com.szwedo.trouble_ticket.dto.TroubleTicketCreateRequest;
import com.szwedo.trouble_ticket.dto.TroubleTicketStatus;
import com.szwedo.trouble_ticket.dto.TroubleTicketSummary;
import org.springframework.stereotype.Service;

@Service
public class TroubleTicketMapper {

    public TroubleTicket map(TroubleTicketCreateRequest request, String tenantId) {

        TroubleTicket ticket = new TroubleTicket();
        ticket.setTenantId(tenantId);
        ticket.setExternalId(request.externalId());
        ticket.setServiceId(request.serviceId());
        ticket.setDescription(request.description());
        ticket.setStatus(TroubleTicketStatus.valueOf(request.status()));
        return ticket;
    }

    public TroubleTicketSummary map(TroubleTicket troubleTicket) {

        TroubleTicketSummary troubleTicketSummary = new TroubleTicketSummary();
        troubleTicketSummary.setDescription(troubleTicket.getDescription());
        troubleTicketSummary.setStatus(troubleTicket.getStatus());
        troubleTicketSummary.setExternalId(troubleTicket.getExternalId());
        troubleTicketSummary.setServiceId(troubleTicket.getServiceId());
        return troubleTicketSummary;
    }
}
