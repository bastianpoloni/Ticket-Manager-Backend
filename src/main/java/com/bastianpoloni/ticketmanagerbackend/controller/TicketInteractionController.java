package com.bastianpoloni.ticketmanagerbackend.controller;

import com.bastianpoloni.ticketmanagerbackend.model.dto.InteractionRequestDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.InteractionResponseDTO;
import com.bastianpoloni.ticketmanagerbackend.service.TicketInteractionService;
import com.bastianpoloni.ticketmanagerbackend.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TicketInteractionController {

    private final TicketInteractionService interactionService;
    private final TicketService ticketService;

    // Obtener interacciones públicas de un ticket específico
    @GetMapping("/{ticketId}/interactions")
    public ResponseEntity<List<InteractionResponseDTO>> getPublicInteractions(@PathVariable String ticketId) {
        List<InteractionResponseDTO> interactions = interactionService.getPublicInteractions(ticketId);
        return ResponseEntity.ok(interactions);
    }

    // Agregar una nueva interacción a un ticket
    @PostMapping("/{ticketId}/interactions")
    public ResponseEntity<InteractionResponseDTO> addInteraction(
            @PathVariable String ticketId,
            @Valid @RequestBody InteractionRequestDTO requestDto) {

        // Por ahora, authorId es null (simulando cliente).
        // Más adelante, cuando implementes Spring Security, aquí extraerás el ID del token.
        String authorId = null;

        InteractionResponseDTO response = interactionService.addInteraction(ticketId, authorId, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Endpoint: Cliente agrega mensaje (requiere ticketId y pin)
    @PostMapping("/{ticketId}/interactions/public")
    public ResponseEntity<InteractionResponseDTO> addPublicInteraction(
            @PathVariable String ticketId,
            @Valid @RequestBody InteractionRequestDTO requestDto,
            @RequestParam String pin) {
        // Validar pin
        ticketService.getTicketByPublicAccess(ticketId, pin); // Método no existe, comentar o implementar si es necesario
        InteractionResponseDTO response = interactionService.addInteraction(ticketId, null, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Endpoint: Agente agrega mensaje (requiere autenticación, aquí se simula con authorId)
    @PostMapping("/{ticketId}/interactions/agent")
    public ResponseEntity<InteractionResponseDTO> addAgentInteraction(
            @PathVariable String ticketId,
            @Valid @RequestBody InteractionRequestDTO requestDto,
            @RequestParam String authorId) {
        InteractionResponseDTO response = interactionService.addInteraction(ticketId, authorId, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}