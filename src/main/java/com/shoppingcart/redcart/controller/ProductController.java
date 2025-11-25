package com.shoppingcart.redcart.controller;

import com.shoppingcart.redcart.dto.ProductRequestDto;
import com.shoppingcart.redcart.dto.ProductResponseDto;
import com.shoppingcart.redcart.services.product.ProductService;
import com.shoppingcart.redcart.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;

    @GetMapping("/")
    public ResponseEntity<ApiResponse> getAllProducts(){
//        try {
//            List<ProductResponseDto> productResponseDtoList = productService.getAllProducts();
//            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", productResponseDtoList));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(), null));
//        }

        List<ProductResponseDto> productResponseDtoList = productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", productResponseDtoList));
    }

    @GetMapping("/id/{productId}")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable Long productId){
        ProductResponseDto productResponseDto = productService.getProductById(productId);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", productResponseDto));
    }

    @GetMapping("/name/{productName}")
    public ResponseEntity<ApiResponse> getProductByName(@PathVariable String productName){
        List<ProductResponseDto> productResponseDto = productService.getProductsByName(productName);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", productResponseDto));
    }


    @GetMapping("/category")
    public ResponseEntity<ApiResponse> getProductsByCategory(@RequestParam String categoryName){
        List<ProductResponseDto> productResponseDtoList = productService.getProductsByCategory(categoryName);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", productResponseDtoList));
    }

    @GetMapping("/brand")
    public ResponseEntity<ApiResponse> getProductsByBrand(@RequestParam String brand){
        List<ProductResponseDto> productResponseDtoList = productService.getProductsByBrand(brand);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", productResponseDtoList));
    }

    @GetMapping("/category-and-brand")
    public ResponseEntity<ApiResponse> getProductsByCategoryAndBrand(@RequestParam String categoryName, @RequestParam String brand){
        List<ProductResponseDto> productResponseDtoList = productService.getProductsByCategoryAndBrand(categoryName, brand);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", productResponseDtoList));
    }

    @GetMapping("/brand-and-name")
    public ResponseEntity<ApiResponse> getProductsByNameAndBrand(@RequestParam String productName, @RequestParam String brand){
        List<ProductResponseDto> productResponseDtoList = productService.getProductsByBrandAndName(brand, productName);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", productResponseDtoList));
    }

    @GetMapping("/count/brand-and-name")
    public ResponseEntity<ApiResponse> countProductsByBrandAndName(@RequestParam String brand, @RequestParam String name){
        Long count = productService.countProductsByBrandAndName(brand, name);

        Map<String, Object> responseMap = Map.of(
                "brand", brand,
                "name", name,
                "count", count
        );

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", responseMap));
    }


    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addProduct(@RequestBody ProductRequestDto requestDto){
        ProductResponseDto responseDto = productService.addProduct(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("Success!", responseDto));
    }

    @PutMapping("/update/{productId}")
    public ResponseEntity<ApiResponse> updateProduct(@RequestBody ProductRequestDto request, @PathVariable Long productId){
        ProductResponseDto responseDto = productService.updateProductById(request, productId);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Updated!", responseDto));
    }

    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long productId){
        productService.deleteProductById(productId);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Deleted!", null));
    }

}
