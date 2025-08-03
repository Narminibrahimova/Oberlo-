package com.example.oberlo.controllers;

import com.example.oberlo.dtos.request.CategoryRequestDto;
import com.example.oberlo.dtos.response.CategoryResponseDto;
import com.example.oberlo.services.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequiredArgsConstructor
@RequestMapping("api/Category/")
public class CategoryController {
    private final ICategoryService categoryService;

    public CategoryController(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    CategoryResponseDto createCategory (CategoryRequestDto categoryRequestDto){
        return null;
    };
    @PutMapping
    CategoryResponseDto updateCategory(Long id, CategoryRequestDto categoryRequestDto){
        return null;
    };
    @GetMapping("{id}")
    CategoryResponseDto getCategory(Long id){
        return null;
    };
    @DeleteMapping
    void  deleteCategory(Long id){

    };
    @GetMapping
    List<CategoryResponseDto> getAllCategories(){
     return null;
    };
}
