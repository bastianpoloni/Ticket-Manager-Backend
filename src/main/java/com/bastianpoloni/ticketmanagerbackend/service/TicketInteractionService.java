package com.bastianpoloni.ticketmanagerbackend.service;

import com.bastianpoloni.ticketmanagerbackend.model.dto.InteractionRequestDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.InteractionResponseDTO;
import com.bastianpoloni.ticketmanagerbackend.model.entity.TicketInteraction;
import com.bastianpoloni.ticketmanagerbackend.model.entity.Ticket;
import com.bastianpoloni.ticketmanagerbackend.model.entity.User;
import com.bastianpoloni.ticketmanagerbackend.repository.TicketInteractionRepository;
import com.bastianpoloni.ticketmanagerbackend.repository.TicketRepository;
import com.bastianpoloni.ticketmanagerbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketInteractionService {

    private final TicketInteractionRepository interactionRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    @Transactional
    // Nota que ahora recibimos "String authorId" como parámetro independiente
    public InteractionResponseDTO addInteraction(String ticketId, String authorId, InteractionRequestDTO requestDto) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado con ID: " + ticketId));

        TicketInteraction interaction = new TicketInteraction();
        interaction.setId(UUID.randomUUID().toString());
        interaction.setTicket(ticket);

        // Extraemos los datos exactamente como se llaman en tu Record
        interaction.setMessage(requestDto.message());
        interaction.setInternal(requestDto.isInternal());
        interaction.setCreatedAt(LocalDateTime.now());

        // Manejo del autor usando el parámetro que llegó al método
        if (authorId != null) {
            User author = userRepository.findById(authorId)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + authorId));
            interaction.setAuthor(author);
        } else {
            interaction.setAuthor(null); // Es un mensaje del cliente sin cuenta asignada
        }

        TicketInteraction savedInteraction = interactionRepository.save(interaction);

        return mapToResponseDto(savedInteraction);
    }

    @Transactional(readOnly = true)
    public List<InteractionResponseDTO> getPublicInteractions(String ticketId) {
        List<TicketInteraction> interactions = interactionRepository
                .findByTicketIdAndIsInternalFalseOrderByCreatedAtAsc(ticketId);

        return interactions.stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    private InteractionResponseDTO mapToResponseDto(TicketInteraction entity) {
        return new InteractionResponseDTO(
                entity.getId(),
                entity.getMessage(),
                entity.isInternal(),
                entity.getCreatedAt()
        );
    }
}