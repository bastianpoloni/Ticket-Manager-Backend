package com.bastianpoloni.ticketmanagerbackend.mapper;


import com.bastianpoloni.ticketmanagerbackend.model.dto.CategoryDTO;
import com.bastianpoloni.ticketmanagerbackend.model.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    // MapStruct genera el código para pasar de Entity a DTO
    CategoryDTO toDTO(Category category);

    // Y viceversa
    Category toEntity(CategoryDTO categoryDTO);
}