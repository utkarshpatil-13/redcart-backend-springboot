package com.shoppingcart.redcart.controller;

import com.shoppingcart.redcart.dto.ImageResponseDto;
import com.shoppingcart.redcart.model.Image;
import com.shoppingcart.redcart.services.image.ImageService;
import com.shoppingcart.redcart.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.sql.SQLException;
import java.util.List;


import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@RestController
@RequiredArgsConstructor
@RequestMapping("/image")
public class ImageController {
    private final ImageService imageService;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse> saveImages(
            @RequestParam List<MultipartFile> files,
            @RequestParam Long productId
    ){
//        return Optional.ofNullable(imageService.addImage(files, productId))
//                .filter(list -> !list.isEmpty())
//                .map(imageResponseDtos -> ResponseEntity.ok(new ApiResponse("Upload success!", imageResponseDtos)))
//                .orElseThrow(() -> new RuntimeException("Upload Failed!"));

        List<ImageResponseDto> imageResponseDtos = imageService.addImage(files, productId);

        try{
            ApiResponse response = new ApiResponse("Upload success!", imageResponseDtos);
            return ResponseEntity.ok(response);
        }
        catch (Exception e){
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Upload failed!", e.getMessage()));
        }
    }


//    @GetMapping("/download/{imageId}")
//    public ResponseEntity<Resource> downloadImage(@PathVariable Long imageId) throws SQLException {
//        Image image = imageService.getImageById(imageId);
//
//        ByteArrayResource resource = new ByteArrayResource(image.getImage().getBytes(1, (int) image.getImage().length()));
//
//        return ResponseEntity.ok()
//                .contentType(MediaType.parseMediaType(image.getFileType()))
//                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+image.getFilename()+"\"")
//                .body(resource);
////                .body(new ApiResponse("Download image", resource));
//    }

    @PutMapping("/image/{imageId}/update")
    public ResponseEntity<ApiResponse> updateImage(@PathVariable Long imageId, @RequestBody MultipartFile file){
        try {
            Image image = imageService.getImageById(imageId);

            if (image != null) {
                imageService.updateImage(file, imageId);
                return ResponseEntity.ok(new ApiResponse("Update success!", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }

        return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Update Failed!", INTERNAL_SERVER_ERROR));
    }

    @DeleteMapping("/image/{imageId}/delete")
    public ResponseEntity<ApiResponse> deleteImage(@PathVariable Long imageId){
        try {
            Image image = imageService.getImageById(imageId);

            if (image != null) {
                imageService.deleteImageById(imageId);
                return ResponseEntity.ok(new ApiResponse("Delete success!", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }

        return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Delete Failed!", INTERNAL_SERVER_ERROR));
    }
}
