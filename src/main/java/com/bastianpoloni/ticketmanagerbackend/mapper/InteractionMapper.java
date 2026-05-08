package com.bastianpoloni.ticketmanagerbackend.mapper;

import com.bastianpoloni.ticketmanagerbackend.model.dto.InteractionResponseDTO;
import com.bastianpoloni.ticketmanagerbackend.model.entity.TicketInteraction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InteractionMapper {

    // Extraemos el nombre del autor. Si el autor es null (es el cliente), MapStruct lo maneja de forma segura.
    @Mapping(source = "author.fullName", target = "authorName")
    InteractionResponseDTO toResponseDTO(TicketInteraction interaction);
}