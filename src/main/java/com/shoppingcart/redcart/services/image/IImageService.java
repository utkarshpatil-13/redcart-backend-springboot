package com.shoppingcart.redcart.services.image;

import com.shoppingcart.redcart.dto.ImageResponseDto;
import com.shoppingcart.redcart.model.Image;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IImageService {
    Image getImageById(Long id);
    void deleteImageById(Long id);
    List<ImageResponseDto> addImage(List<MultipartFile> files, Long productId);
    ImageResponseDto updateImage(MultipartFile file, Long imageId);
}
