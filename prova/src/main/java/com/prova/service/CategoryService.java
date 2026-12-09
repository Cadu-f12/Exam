package com.prova.service;

import com.prova.dto.request.CategoryRequest;
import com.prova.dto.response.CategoryResponse;
import com.prova.entity.Category;
import com.prova.mapper.CategoryMapper;
import com.prova.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper mapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper mapper) {
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    public CategoryResponse createCategory(CategoryRequest request) {
        System.out.println(request);
        Category category = mapper.toCategory(request);

        System.out.println(category);

        return mapper.toResponse(categoryRepository.save(category));
    }

    public List<CategoryResponse> listCategories() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryResponse> categoryResponses = new ArrayList<>();

        for (Category category : categories) {
            categoryResponses.add(mapper.toResponse(category));
        }

        return categoryResponses;
    }



}
