package com.shoppingcart.redcart.services.image;

import com.shoppingcart.redcart.dto.ImageResponseDto;
import com.shoppingcart.redcart.exceptions.resource.ResourceNotFoundException;
import com.shoppingcart.redcart.exceptions.system.DatabaseException;
import com.shoppingcart.redcart.exceptions.system.file.FileProcessingException;
import com.shoppingcart.redcart.exceptions.validation.file.EmptyFileException;
import com.shoppingcart.redcart.model.Image;
import com.shoppingcart.redcart.model.Product;
import com.shoppingcart.redcart.repositories.ImageRepository;
import com.shoppingcart.redcart.repositories.ProductRepository;
import com.shoppingcart.redcart.services.aws.S3Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageService implements IImageService{

    private final ImageRepository imageRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final S3Service s3Service;

    @Override
    public Image getImageById(Long id) {
        return imageRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Image not found with id "+id));
    }

    @Transactional
    @Override
    public void deleteImageById(Long id) {
        Image image = getImageById(id);

        try{
            String oldKey = image.getS3Key();
            s3Service.deleteFile(oldKey);
            imageRepository.delete(image);
        }
        catch (Exception e){
            throw new DatabaseException("Failed to delete image with id: "+id, e);
        }

    }

    @Transactional
    @Override
    public List<ImageResponseDto> addImage(List<MultipartFile> files, Long productId) {

        if(files == null || files.isEmpty()){
            throw new EmptyFileException("No files provided for upload");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!"));

        List<ImageResponseDto> responseDtos = new ArrayList<>();
//        String buildImageUrl = "/image/download/";

        for(MultipartFile file : files){
//            try{
//                Image image = new Image();
//                image.setFilename(file.getOriginalFilename());
//                image.setFileType(file.getContentType());
//                image.setImage(new SerialBlob(file.getBytes()));
//
//                product.addImage(image);
//
////                String downloadUrl = buildImageUrl + image.getId();
////                image.setDownloadUrl(downloadUrl);
//
//                Image savedImage = imageRepository.save(image);
//                savedImage.setDownloadUrl(buildImageUrl + savedImage.getId());
//                responseDtos.add(modelMapper.map(image, ImageResponseDto.class));
//            }
//            catch (IOException e){
//                throw new FileProcessingException("Failed to read file bytes for "+file.getOriginalFilename(), e);
//            }
//            catch (SQLException e){
//                throw new DatabaseException("Failed to save image in database ", e);
//            }

            // s3 service code
            String imageUrl = s3Service.uploadFile(file);

            Image image = new Image();
            image.setFilename(file.getOriginalFilename());
            image.setFileType(file.getContentType());
            image.setDownloadUrl(imageUrl);
            image.setProduct(product);

            String s3Key = imageUrl.substring(imageUrl.lastIndexOf('/') + 1);

            image.setS3Key(s3Key);
            Image saved = imageRepository.save(image);

            responseDtos.add(modelMapper.map(saved, ImageResponseDto.class));
        }

        return responseDtos;
    }

    @Transactional
    @Override
    public ImageResponseDto updateImage(MultipartFile file, Long imageId) {

        if(file == null || file.isEmpty()){
            throw new EmptyFileException("File cannot be empty for update");
        }

        Image image = getImageById(imageId);

        try{
            image.setFilename(file.getOriginalFilename());
            image.setFileType(file.getContentType());

            String oldKey = image.getS3Key();
            String newImageUrl = s3Service.updateFile(file, oldKey);

            String newS3Key = newImageUrl.substring(newImageUrl.lastIndexOf('/') + 1);
            image.setS3Key(newS3Key);
            image.setDownloadUrl(newImageUrl);

//            image.setImage(new SerialBlob(file.getBytes()));
        }
        catch (Exception e){
            throw new RuntimeException("Failed to update the image");
        }
//        catch (IOException e){
//            throw new FileProcessingException("Failed to read file bytes for "+file.getOriginalFilename(), e);
//        }
//        catch (SQLException e){
//            throw new DatabaseException("Failed to save image in database ", e);
//        }

        return modelMapper.map(image, ImageResponseDto.class);
    }
}
