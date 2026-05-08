package com.bastianpoloni.ticketmanagerbackend.controller;

import com.bastianpoloni.ticketmanagerbackend.model.dto.TicketAccessDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.TicketRequestDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.TicketResponseDTO;
import com.bastianpoloni.ticketmanagerbackend.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    // Crear ticket público
    @PostMapping
    public ResponseEntity<TicketCreatedResponse> createTicket(@Valid @RequestBody TicketRequestDTO requestDTO) {
        var result = ticketService.createPublicTicket(requestDTO);
        return ResponseEntity.ok(new TicketCreatedResponse(result.ticket(), result.rawPin()));
    }

    // Consultar ticket público por ID y PIN
    @PostMapping("/access")
    public ResponseEntity<TicketResponseDTO> getTicketByAccess(@Valid @RequestBody TicketAccessDTO accessDTO) {
        return ResponseEntity.ok(ticketService.getTicketPublicView(accessDTO));
    }

    // Listar todos los tickets (para agentes)
    @GetMapping
    public ResponseEntity<List<TicketResponseDTO>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTicketsForAgents());
    }

    // DTO de respuesta para la creación (incluye el PIN en texto plano)
    public record TicketCreatedResponse(TicketResponseDTO ticket, String pin) {}
}

