package com.shoppingcart.redcart.dto;

import lombok.Data;

@Data
public class ImageResponseDto {
    private Long imageId;
    private String filename;
    private String fileType;
    private String downloadUrl;
}
