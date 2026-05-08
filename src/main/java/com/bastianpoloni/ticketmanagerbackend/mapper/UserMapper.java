package com.bastianpoloni.ticketmanagerbackend.mapper;

import com.bastianpoloni.ticketmanagerbackend.model.dto.UserRegisterRequestDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.UserResponseDTO;
import com.bastianpoloni.ticketmanagerbackend.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "role", ignore = true)
    User toEntity(UserRegisterRequestDTO dto);

    @Mapping(source = "role.name", target = "roleName")
    UserResponseDTO toResponseDTO(User user);
}

