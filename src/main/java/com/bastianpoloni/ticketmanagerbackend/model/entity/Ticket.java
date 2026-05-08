package com.bastianpoloni.ticketmanagerbackend.model.entity;
import com.bastianpoloni.ticketmanagerbackend.model.enums.Priority;
import com.bastianpoloni.ticketmanagerbackend.model.enums.Status;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ticket {

    @Id
    @Column(length = 20)
    private String id; // Example: TKT-2026-X8Y2

    @Column(name = "pin_hash", nullable = false)
    private String pinHash;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "customer_email", nullable = false)
    private String customerEmail;

    @Column(name = "customer_rut")
    private String customerRut;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    private Priority priority; // Use English Enums: LOW, MEDIUM, HIGH, URGENT

    @Enumerated(EnumType.STRING)
    private Status status; // Use English Enums: NEW, IN_PROGRESS, RESOLVED, CLOSED

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_agent_id")
    private User assignedAgent;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
