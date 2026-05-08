package com.bastianpoloni.ticketmanagerbackend.model.dto;

import java.time.LocalDateTime;

public record InteractionResponseDTO(
        String authorName,
        String message,
        boolean isInternal,
        LocalDateTime createdAt
) {}