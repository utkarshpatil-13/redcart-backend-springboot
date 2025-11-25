package com.shoppingcart.redcart.controller;

import com.shoppingcart.redcart.dto.CategoryRequestDto;
import com.shoppingcart.redcart.dto.CategoryResponseDto;
import com.shoppingcart.redcart.services.category.CategoryService;
import com.shoppingcart.redcart.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/")
    public ResponseEntity<ApiResponse> getAllCategories(){
        List<CategoryResponseDto> categories = categoryService.getAllCategories();
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Found!", categories));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addCategory(@RequestBody CategoryRequestDto requestDto){
        CategoryResponseDto responseDto = categoryService.addCategory(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("Category created", responseDto));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse> getCategoryById(@PathVariable Long categoryId){
        CategoryResponseDto responseDto = categoryService.getCategoryById(categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Found!", responseDto));
    }

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<ApiResponse> getCategoryByName(@PathVariable String categoryName){
        CategoryResponseDto responseDto = categoryService.getCategoryByName(categoryName);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Found!", responseDto));
    }

    @DeleteMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse> deleteCategoryById(@PathVariable Long categoryId){
        categoryService.deleteCategory(categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Category deleted!", null));
    }

    @PutMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse> updateCategoryById(@RequestBody CategoryRequestDto categoryRequestDto, @PathVariable Long categoryId){
        CategoryResponseDto responseDto = categoryService.updateCategory(categoryRequestDto, categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Updated!", responseDto));
    }
}
