package com.bastianpoloni.ticketmanagerbackend.model.dto;

public record UserResponseDTO(
        String id,
        String fullName,
        String email,
        String roleName
) {}

