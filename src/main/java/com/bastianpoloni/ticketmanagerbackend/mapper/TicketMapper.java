package com.bastianpoloni.ticketmanagerbackend.mapper;

import com.bastianpoloni.ticketmanagerbackend.model.dto.TicketRequestDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.TicketResponseDTO;
import com.bastianpoloni.ticketmanagerbackend.model.entity.Ticket;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TicketMapper {

    // Mapeamos el nombre de la categoría desde la entidad relacional al DTO
    @Mapping(source = "category.name", target = "categoryName")
    TicketResponseDTO toResponseDTO(Ticket ticket);

    // Ignoramos campos que no vienen en el request (como el ID o el PIN) para evitar sobreescrituras accidentales
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "pinHash", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "priority", ignore = true)
    @Mapping(target = "category", ignore = true) // La categoría se debe buscar por ID en el Service
    Ticket toEntity(TicketRequestDTO requestDTO);
}