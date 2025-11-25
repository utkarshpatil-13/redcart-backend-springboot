package com.shoppingcart.redcart.services.product;

import com.shoppingcart.redcart.exceptions.resource.AlreadyExistsException;
import com.shoppingcart.redcart.exceptions.resource.ResourceNotFoundException;
import com.shoppingcart.redcart.exceptions.system.DatabaseException;
import com.shoppingcart.redcart.model.Category;
import com.shoppingcart.redcart.model.Product;
import com.shoppingcart.redcart.repositories.CategoryRepository;
import com.shoppingcart.redcart.repositories.ProductRepository;
import com.shoppingcart.redcart.dto.ProductRequestDto;
import com.shoppingcart.redcart.dto.ProductResponseDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService{

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Transactional
    @Override
    public ProductResponseDto addProduct(ProductRequestDto request) {

        // 1. check if the category is found in DB
        // 2. If yes, set it inside the product
        // 3. If not, create a new category
        // 4. save the product by adding the category

        if (productRepository.existsByName(request.getName())) {
            throw new AlreadyExistsException("Product already exists!");
        }

//        Category category = Optional.ofNullable(categoryRepository.findByName(request.getCategory().getName()))
//                .orElseGet(() -> {
//                    Category category1 = new Category();
//                    category1.setName(request.getCategory().getName());
//
//                    return categoryRepository.save(category1);
//                });

        Category category = categoryRepository.findByName(request.getCategory());
        if(category == null){
            category = new Category();
            category.setName(request.getCategory());
            categoryRepository.save(category);
        }

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .brand(request.getBrand())
                .inventory(request.getInventory())
                .build();

        category.addProduct(product);

        Product createdProduct = productRepository.save(product);

        return modelMapper.map(createdProduct, ProductResponseDto.class);
    }

    @Override
    public ProductResponseDto getProductById(Long productId) {
        return modelMapper.map(productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!")), ProductResponseDto.class);
    }

    @Override
    public void deleteProductById(Long productId) {
        productRepository.findById(productId)
                .ifPresentOrElse(product -> productRepository.delete(product),
                        () -> {
                            throw new ResourceNotFoundException("Product not found");
                        }
                );
    }

    @Transactional
    @Override
    public ProductResponseDto updateProductById(ProductRequestDto request, Long productId) {
        // 1. check if the product exists
        // 2. If yes, map it to the existing product
        // 3. If no, throw the exception
        // 4. save the product

//        return productRepository.findById(productId)
//                .map(existingProduct -> updateProduct(existingProduct, request))
//                .map(newProduct -> productRepository.save(newProduct))
//                .orElseThrow(() -> new ResourceNotFoundException("Product not found!"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!"));

        updateProduct(product, request);

        return modelMapper.map(product, ProductResponseDto.class);


//        return productRepository.findById(productId)
//                .map(product -> updateProduct(product, request))
//                .map(updatedProduct -> modelMapper.map(updatedProduct, ProductResponseDto.class))
//                .orElseThrow(() -> new ResourceNotFoundException("Product not found!"));

//        Product product = productRepository.findById(productId)
//                .orElseThrow(() -> new ResourceNotFoundException("Product not found!"));
//
//        updateProduct(product, request);
//
//        return modelMapper.map(product, ProductResponseDto.class);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {

        List<Product> products = productRepository.findAll();

        if(products.isEmpty()){
            throw new ResourceNotFoundException("products not found!");
        }

        return products.stream()
                .map(product -> modelMapper.map(product, ProductResponseDto.class))
                .toList();
    }
    public void updateProduct(Product existingProduct, ProductRequestDto request){
        if(request.getName() != null) existingProduct.setName(request.getName());
        if(request.getBrand() != null) existingProduct.setBrand(request.getBrand());
        if(request.getPrice() != null) existingProduct.setPrice(request.getPrice());
        if(request.getDescription() != null) existingProduct.setDescription(request.getDescription());
        if(request.getInventory() != 0) existingProduct.setInventory(request.getInventory());

        if(request.getCategory() != null){
            Category category = Optional.ofNullable(categoryRepository.findByName(request.getCategory()))
                    .orElseThrow(() -> new ResourceNotFoundException(request.getCategory()+" category not found!"));
            existingProduct.setCategory(category);
        }
//        return existingProduct;
    }

    @Override
    public List<ProductResponseDto> getProductsByCategory(String category) {
        List<Product> products = productRepository.findByCategoryName(category);

        if(products.isEmpty()){
            throw new ResourceNotFoundException("products not found!");
        }

        return products.stream()
                .map(product -> modelMapper.map(product, ProductResponseDto.class))
                .toList();
    }

    @Override
    public List<ProductResponseDto> getProductsByBrand(String brand) {

        List<Product> products = productRepository.findByBrand(brand);

        if(products.isEmpty()){
            throw new ResourceNotFoundException("products not found!");
        }

        return products.stream()
                .map(product -> modelMapper.map(product, ProductResponseDto.class))
                .toList();
    }

    @Override
    public List<ProductResponseDto> getProductsByCategoryAndBrand(String category, String brand) {

        List<Product> products = productRepository.findByCategoryNameAndBrand(category, brand);

        if(products.isEmpty()){
            throw new ResourceNotFoundException("products not found!");
        }

        return products.stream()
                .map(product -> modelMapper.map(product, ProductResponseDto.class))
                .toList();
    }

    @Override
    public List<ProductResponseDto> getProductsByName(String name) {

        List<Product> products = productRepository.findByCategoryName(name);

        if(products.isEmpty()){
            throw new ResourceNotFoundException("products not found!");
        }

        return products.stream()
                .map(product -> modelMapper.map(product, ProductResponseDto.class))
                .toList();
    }

    @Override
    public List<ProductResponseDto> getProductsByBrandAndName(String brand, String name) {

        List<Product> products = productRepository.findByBrandAndName(brand, name);

        if(products.isEmpty()){
            throw new ResourceNotFoundException("products not found!");
        }

        return products.stream()
                .map(product -> modelMapper.map(product, ProductResponseDto.class))
                .toList();
    }

    @Override
    public Long countProductsByBrandAndName(String brand, String name) {
        return productRepository.countByBrandAndName(brand, name);
    }
}
