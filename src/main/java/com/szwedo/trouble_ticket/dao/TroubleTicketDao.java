package com.szwedo.trouble_ticket.dao;

import com.szwedo.trouble_ticket.domain.TroubleTicket;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class TroubleTicketDao {

    private final EntityManager entityManager;

    public Optional<TroubleTicket> findByTenantAndExternalId(String tenantId, String externalId) {

        TypedQuery<TroubleTicket> query = entityManager.createNamedQuery("TroubleTicket.findByTenantAndExternalId", TroubleTicket.class);
        query.setParameter("tenantId", tenantId);
        query.setParameter("externalId", externalId);
        return query.getResultStream().findFirst();
    }

    @Transactional
    public void createTroubleTicket(TroubleTicket troubleTicket) {

        entityManager.persist(troubleTicket);
    }

    public List<TroubleTicket> findAllByTenantId(String tenantId) {

        TypedQuery<TroubleTicket> query = entityManager.createNamedQuery("TroubleTicket.findByTenant", TroubleTicket.class);
        query.setParameter("tenantId", tenantId);
        return query.getResultStream().toList();
    }

    public Optional<TroubleTicket> findByIdAndTenantId(String id, String tenantId) {

        TypedQuery<TroubleTicket> query = entityManager.createNamedQuery("TroubleTicket.findByIdAndTenantId", TroubleTicket.class);
        query.setParameter("id", id);
        query.setParameter("tenantId", tenantId);
        return query.getResultStream().findFirst();
    }

    @Transactional
    public void update(TroubleTicket ticket) {

        entityManager.merge(ticket);
    }
}
