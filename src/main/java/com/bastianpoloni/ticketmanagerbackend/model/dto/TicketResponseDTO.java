package com.bastianpoloni.ticketmanagerbackend.model.dto;

import java.time.LocalDateTime;

public record TicketResponseDTO(
        String id,
        String title,
        String description,
        String status,
        String priority,
        String categoryName,
        LocalDateTime createdAt
) {}