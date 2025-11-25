package com.shoppingcart.redcart.services.category;

import com.shoppingcart.redcart.exceptions.resource.AlreadyExistsException;
import com.shoppingcart.redcart.exceptions.resource.ResourceNotFoundException;
import com.shoppingcart.redcart.model.Category;
import com.shoppingcart.redcart.repositories.CategoryRepository;
import com.shoppingcart.redcart.dto.CategoryRequestDto;
import com.shoppingcart.redcart.dto.CategoryResponseDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public CategoryResponseDto getCategoryById(Long id) {
        return modelMapper.map(categoryRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found!")), CategoryResponseDto.class);
    }

    @Override
    public CategoryResponseDto getCategoryByName(String name) {
        return modelMapper.map(Optional.ofNullable(categoryRepository
                        .findByName(name))
                .orElseThrow(() -> new ResourceNotFoundException("Category not found!")), CategoryResponseDto.class);
    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {

        List<Category> categories = categoryRepository.findAll();

        if(categories.isEmpty()){
            throw new ResourceNotFoundException("Categories not found!");
        }

        return categories.stream()
                .map(category -> modelMapper.map(category, CategoryResponseDto.class))
                .toList();
    }

    @Transactional
    @Override
    public CategoryResponseDto addCategory(CategoryRequestDto request) {

        if (categoryRepository.existsByName(request.getName())) {
            throw new AlreadyExistsException("Category already exists!");
        }

        Category category = Category.builder()
                .name(request.getName())
                .build();

        categoryRepository.save(category);

        return modelMapper.map(category, CategoryResponseDto.class);
    }

    @Transactional
    @Override
    public CategoryResponseDto updateCategory(CategoryRequestDto request, Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found!"));

        if (request.getName() != null) category.setName(request.getName());

        return modelMapper.map(category, CategoryResponseDto.class);
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.findById(id).ifPresentOrElse(categoryRepository::delete, () -> {
            throw new ResourceNotFoundException("Category not found!");
        });
    }
}
