package com.bastianpoloni.ticketmanagerbackend.service;

import com.bastianpoloni.ticketmanagerbackend.mapper.TicketMapper;
import com.bastianpoloni.ticketmanagerbackend.model.dto.TicketAccessDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.TicketRequestDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.TicketResponseDTO;
import com.bastianpoloni.ticketmanagerbackend.model.entity.Category;
import com.bastianpoloni.ticketmanagerbackend.model.entity.Ticket;
import com.bastianpoloni.ticketmanagerbackend.model.enums.Priority;
import com.bastianpoloni.ticketmanagerbackend.model.enums.Status;
import com.bastianpoloni.ticketmanagerbackend.repository.CategoryRepository;
import com.bastianpoloni.ticketmanagerbackend.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;
    private final TicketMapper ticketMapper;

    /**
     * Crea un nuevo reclamo público.
     * Retorna un record temporal con el DTO de respuesta y el PIN en texto plano
     * para mostrárselo al cliente una única vez.
     */
    @Transactional
    public TicketCreatedResult createPublicTicket(TicketRequestDTO requestDTO) {

        // 1. Buscar la categoría en la base de datos
        Category category = categoryRepository.findById(requestDTO.categoryId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        // 2. Mapear DTO a Entidad
        Ticket ticket = ticketMapper.toEntity(requestDTO);

        // 3. Lógica de negocio: Asignar ID, Categoría y PIN
        ticket.setId("TKT-" + (100000 + new Random().nextInt(900000)));
        ticket.setCategory(category);

        String rawPin = String.format("%06d", new Random().nextInt(999999));
        ticket.setPinHash(passwordEncoder.encode(rawPin));

        ticket.setStatus(Status.NEW);
        ticket.setPriority(Priority.MEDIUM);

        // 4. Guardar en la base de datos
        Ticket savedTicket = ticketRepository.save(ticket);

        // 5. Retornar el DTO seguro + el PIN sin encriptar (solo para esta vista)
        TicketResponseDTO responseDTO = ticketMapper.toResponseDTO(savedTicket);
        return new TicketCreatedResult(responseDTO, rawPin);
    }

    /**
     * Permite a un cliente consultar su ticket usando su ID y su PIN.
     */
    @Transactional(readOnly = true)
    public TicketResponseDTO getTicketPublicView(TicketAccessDTO accessDTO) {

        Ticket ticket = ticketRepository.findById(accessDTO.id())
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado"));

        // Verificar que el PIN proporcionado coincida con el hash de la BD
        if (!passwordEncoder.matches(accessDTO.pin(), ticket.getPinHash())) {
            throw new RuntimeException("PIN de acceso inválido");
        }

        return ticketMapper.toResponseDTO(ticket);
    }

    /**
     * Método interno para que los agentes vean todos los tickets.
     */
    @Transactional(readOnly = true)
    public List<TicketResponseDTO> getAllTicketsForAgents() {
        return ticketRepository.findAll().stream()
                .map(ticketMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Permite obtener un ticket validando el pin (para uso en controladores públicos).
     */
    public Ticket getTicketByPublicAccess(String ticketId, String pin) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado"));
        if (!passwordEncoder.matches(pin, ticket.getPinHash())) {
            throw new RuntimeException("PIN de acceso inválido");
        }
        return ticket;
    }

    // --- Record auxiliar interno para la creación ---
    // Usamos esto porque el PIN en texto plano NO debe guardarse en el TicketResponseDTO normal.
    public record TicketCreatedResult(TicketResponseDTO ticket, String rawPin) {}
}