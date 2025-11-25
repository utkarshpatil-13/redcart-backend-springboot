package com.shoppingcart.redcart.dto;

import com.shoppingcart.redcart.model.Category;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequestDto {
    private String name;
    private String brand;
    private String description;
    private BigDecimal price;
    private Integer inventory;
    private String category;
}
