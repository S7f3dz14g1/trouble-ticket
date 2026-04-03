package com.szwedo.trouble_ticket.mapper;

import com.szwedo.trouble_ticket.domain.Note;
import com.szwedo.trouble_ticket.domain.TroubleTicket;
import com.szwedo.trouble_ticket.dto.NoteCreateRequest;
import com.szwedo.trouble_ticket.dto.NoteResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class NoteMapper {

    public NoteResponse map(Note note) {

        NoteResponse response = new NoteResponse(note.getId(), note.getText(), note.getDate());
        return response;
    }


    public Note map(NoteCreateRequest request, TroubleTicket ticket) {

        Note note = new Note();
        note.setText(request.text());
        note.setTicket(ticket);
        note.setId(UUID.randomUUID().toString());
        note.setDate(LocalDateTime.now());
        return note;
    }
}
