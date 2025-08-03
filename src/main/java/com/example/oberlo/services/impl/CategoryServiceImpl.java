package com.example.oberlo.services.impl;

import com.example.oberlo.dtos.request.CategoryRequestDto;
import com.example.oberlo.dtos.response.CategoryResponseDto;
import com.example.oberlo.repositories.CategoryRepository;
import com.example.oberlo.services.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor//bunu asagidaki final ucun birde construktor yazmamaq ucun avtomatik konstruktor yaradir
public class CategoryServiceImpl implements ICategoryService {

//repositoryden hansi entitye bagli oldugunu gosterdik
    //indi ise servicede hansi repositorye aid oldugunu gosteririk
    //buna dependency injection deyilir
   //bunu yazmagin 2 yolu var biri private final birii ise autowired di

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
        return null;
    }

    @Override
    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto categoryRequestDto) {
        return null;
    }

    @Override
    public CategoryResponseDto getCategory(Long id) {
        return null;
    }

    @Override
    public void deleteCategory(Long id) {

    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {
        return List.of();
    }
}
