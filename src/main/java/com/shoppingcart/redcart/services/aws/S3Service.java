package com.shoppingcart.redcart.services.aws;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class S3Service {
    private final S3Client s3Client;

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    public String uploadFile(MultipartFile file){
        String fileName = UUID.randomUUID() +"_"+ file.getOriginalFilename();

        try{
            PutObjectRequest putRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(fileName)
//                    .acl("public-read")
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(
                    putRequest,
                    RequestBody.fromBytes(file.getBytes())
            );

            return "https://" + bucketName + ".s3.amazonaws.com/" + fileName;
        }
        catch (Exception e){
            throw new RuntimeException("Failed to upload file to s3 - s3Service " + e);
        }
    }

    public String updateFile(MultipartFile file, String oldKey) {

        try{
            // delete old file
            deleteFile(oldKey);

            // Generate new key
            String newKey = UUID.randomUUID() +"_"+ file.getOriginalFilename();

            PutObjectRequest putRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(newKey)
                    .contentType(file.getContentType())
//                    .acl("public-read")
                    .build();

            s3Client.putObject(putRequest, RequestBody.fromBytes(file.getBytes()));

            return "https://" + bucketName + ".s3.amazonaws.com/" + newKey;
        }
        catch (Exception e){
            throw new RuntimeException("Failed to update the file in s3 - s3Service " + e);
        }
    }

    public void deleteFile(String key){
        try{
            DeleteObjectRequest deleteRequest = DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();

            s3Client.deleteObject(deleteRequest);
        }
        catch (Exception e){
            throw new RuntimeException("Failed to delete the file in s3 - s3Service "+e);
        }
    }

}
