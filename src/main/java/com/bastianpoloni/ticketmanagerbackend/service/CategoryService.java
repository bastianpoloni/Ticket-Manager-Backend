package com.bastianpoloni.ticketmanagerbackend.service;

import com.bastianpoloni.ticketmanagerbackend.model.dto.CategoryDTO;
import com.bastianpoloni.ticketmanagerbackend.model.entity.Category;
import com.bastianpoloni.ticketmanagerbackend.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public List<CategoryDTO> getAllActiveCategories() {
        // Traemos las entidades de la base de datos
        List<Category> categories = categoryRepository.findByIsActiveTrue();

        // Las mapeamos al CategoryDTO
        return categories.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public CategoryDTO createCategory(CategoryDTO categoryDto) {
        // Transformamos el DTO de entrada en una Entidad para la BD
        Category category = new Category();

        // Mantenemos tu lógica de generación de UUID
        category.setId(UUID.randomUUID().toString());

        // Usamos los métodos del Java Record (sin el 'get')
        category.setName(categoryDto.name());
        category.setDescription(categoryDto.description());
        category.setActive(true); // Las categorías nuevas nacen activas por defecto

        // Guardamos en la base de datos
        Category savedCategory = categoryRepository.save(category);

        // Devolvemos el DTO actualizado con los datos guardados
        return mapToDto(savedCategory);
    }

    // Método auxiliar para no repetir código de mapeo
    private CategoryDTO mapToDto(Category entity) {
        return new CategoryDTO(
                entity.getId(),
                entity.getName(),
                entity.getDescription()
        );
    }
}