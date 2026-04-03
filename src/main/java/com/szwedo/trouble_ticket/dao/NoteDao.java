package com.szwedo.trouble_ticket.dao;

import com.szwedo.trouble_ticket.domain.Note;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class NoteDao {

    private final EntityManager entityManager;

    @Transactional
    public void createTroubleTicket(Note note) {

        entityManager.persist(note);
    }
}
