package com.bastianpoloni.ticketmanagerbackend.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ticket_interactions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TicketInteraction {
    @Id
    @Column(length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_user_id")
    private User author; // Puede ser null si el mensaje es del cliente

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(name = "is_internal")
    private boolean isInternal = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}