package com.bastianpoloni.ticketmanagerbackend.model.dto;

import jakarta.validation.constraints.NotBlank;

public record InteractionRequestDTO(
        @NotBlank String message,
        boolean isInternal // Solo usado por agentes
) {}