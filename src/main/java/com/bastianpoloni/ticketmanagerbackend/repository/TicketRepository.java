package com.bastianpoloni.ticketmanagerbackend.repository;

import com.bastianpoloni.ticketmanagerbackend.model.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, String> {
    Optional<Ticket> findByIdAndPinHash(String id, String pinHash);
    List<Ticket> findByCustomerEmail(String customerEmail);
}
