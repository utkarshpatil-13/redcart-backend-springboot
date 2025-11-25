package com.shoppingcart.redcart.services.category;

import com.shoppingcart.redcart.dto.CategoryRequestDto;
import com.shoppingcart.redcart.dto.CategoryResponseDto;

import java.util.List;

public interface ICategoryService {
    CategoryResponseDto getCategoryById(Long id);
    CategoryResponseDto getCategoryByName(String name);
    List<CategoryResponseDto> getAllCategories();
    CategoryResponseDto addCategory(CategoryRequestDto request);
    CategoryResponseDto updateCategory(CategoryRequestDto request, Long id);
    void deleteCategory(Long id);
}
