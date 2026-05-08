package com.bastianpoloni.ticketmanagerbackend.repository;

import com.bastianpoloni.ticketmanagerbackend.model.entity.TicketInteraction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketInteractionRepository extends JpaRepository<TicketInteraction, String> {
    List<TicketInteraction> findByTicketIdAndIsInternalFalseOrderByCreatedAtAsc(String ticketId);

    // Obtiene todo el historial (mensajes públicos e internos) para la vista del agente
    List<TicketInteraction> findByTicketIdOrderByCreatedAtAsc(String ticketId);
}
