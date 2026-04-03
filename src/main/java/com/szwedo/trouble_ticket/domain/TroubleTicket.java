package com.szwedo.trouble_ticket.domain;

import com.szwedo.trouble_ticket.dto.TroubleTicketStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "trouble_ticket",
        uniqueConstraints = @UniqueConstraint(columnNames = {"tenant_id", "external_id"}))
@NamedQuery(
        name = "TroubleTicket.findByTenantAndExternalId",
        query = "SELECT t FROM TroubleTicket t WHERE t.tenantId = :tenantId AND t.externalId = :externalId"
)
@NamedQuery(
        name = "TroubleTicket.findByTenant",
        query = "SELECT t FROM TroubleTicket t WHERE t.tenantId = :tenantId"
)
@NamedQuery(
        name = "TroubleTicket.findByIdAndTenantId",
        query = "SELECT t FROM TroubleTicket t WHERE t.id = :id AND t.tenantId = :tenantId"
)
public class TroubleTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String tenantId;

    private String externalId;

    private Long serviceId;

    private String description;

    @Enumerated(EnumType.STRING)
    private TroubleTicketStatus status;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL)
    private List<Note> notes = new ArrayList<>();
}
