package com.shoppingcart.redcart.services.product;

import com.shoppingcart.redcart.dto.ProductRequestDto;
import com.shoppingcart.redcart.dto.ProductResponseDto;

import java.util.List;

public interface IProductService {
    ProductResponseDto addProduct(ProductRequestDto product);
    ProductResponseDto getProductById(Long productId);
    void deleteProductById(Long productId);

    ProductResponseDto updateProductById(ProductRequestDto existing, Long productId);

    List<ProductResponseDto> getAllProducts();

    List<ProductResponseDto> getProductsByCategory(String category);
    List<ProductResponseDto> getProductsByBrand(String brand);
    List<ProductResponseDto> getProductsByCategoryAndBrand(String category, String brand);
    List<ProductResponseDto> getProductsByName(String name);
    List<ProductResponseDto> getProductsByBrandAndName(String brand, String name); // ex. name = phone and brand = samsung
    Long countProductsByBrandAndName(String brand, String name);


}
