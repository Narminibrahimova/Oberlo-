package com.example.oberlo.services;

import com.example.oberlo.dtos.request.CategoryRequestDto;
import com.example.oberlo.dtos.response.CategoryResponseDto;

import java.util.List;

public interface ICategoryService {
    CategoryResponseDto createCategory (CategoryRequestDto categoryRequestDto);
    CategoryResponseDto updateCategory(Long id, CategoryRequestDto categoryRequestDto);
    CategoryResponseDto getCategory(Long id);
    void  deleteCategory(Long id);
    List<CategoryResponseDto> getAllCategories();
}
