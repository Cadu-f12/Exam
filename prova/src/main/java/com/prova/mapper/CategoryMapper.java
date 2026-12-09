package com.prova.mapper;

import com.prova.dto.request.CategoryRequest;
import com.prova.dto.response.CategoryResponse;
import com.prova.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toCategory(CategoryRequest request) {
        return new Category(
                null,
                request.name(),
                request.description()
        );
    }

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }
}
