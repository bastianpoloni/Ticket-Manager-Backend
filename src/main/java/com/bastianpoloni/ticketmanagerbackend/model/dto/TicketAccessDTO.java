package com.bastianpoloni.ticketmanagerbackend.model.dto;
import jakarta.validation.constraints.NotBlank;

public record TicketAccessDTO(
        @NotBlank String id,
        @NotBlank String pin
) {}