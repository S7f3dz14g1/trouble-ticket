package com.szwedo.trouble_ticket.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "note")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String text;

    private LocalDateTime date;

    @ManyToOne
    @JoinColumn(name = "ticket_id")
    private TroubleTicket ticket;
}