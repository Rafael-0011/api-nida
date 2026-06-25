package com.blametech.api_nida.storage;

import com.blametech.api_nida.model.dto.req.FileUploadDtoReq;
import com.blametech.api_nida.repository.FileRepository;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class MinioStorageService implements StorageService {

    private final MinioClient minioClient;

    @Value("${minio.bucket.name}")
    private String bucketName;

    @Override
    public void uploadFile(FileUploadDtoReq file) {
        String objectName = generateObjectNameFile();
        log.info("Uploading file to bucket '{}' with object name '{}'", bucketName, objectName);

        try (InputStream inputStream = file.inputStream()) {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .stream(inputStream, file.size(), -1)
                            .contentType(file.mimeType())
                            .build());

            log.info("File uploaded successfully: {}", objectName);

        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to upload file '{}' to bucket '{}': {}", objectName, bucketName, e.getMessage(), e);
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to upload file. Please try again later."
            );
        }
    }

    @Override
    public void updateFile(FileUploadDtoReq file) {
        validateObjectName(file.objectName());
        String newObjectName = generateObjectNameFile();
        log.info("Updating file '{}' in bucket '{}'", file.objectName(), bucketName);

        try (InputStream inputStream = file.inputStream()) {
            removeFile(file.objectName());

            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(newObjectName)
                            .stream(inputStream, file.size(), -1)
                            .contentType(file.mimeType())
                            .build());

            log.info("File updated successfully. Old: '{}', New: '{}'", file.objectName(), newObjectName);

        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to update file '{}' in bucket '{}': {}", file.objectName(), bucketName, e.getMessage(), e);
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to update file. Please try again later."
            );
        }
    }

    @Override
    public void removeFile(String objectName) {
        validateObjectName(objectName);
        log.info("Removing file '{}' from bucket '{}'", objectName, bucketName);

        try {
            minioClient.removeObject(
                    RemoveObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .build());

            log.info("File removed successfully: {}", objectName);

        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to remove file '{}' from bucket '{}': {}", objectName, bucketName, e.getMessage(), e);
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to remove file. Please try again later."
            );
        }
    }

    private void validateObjectName(String objectName) {
        if (objectName == null || objectName.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Object name must not be null or blank."
            );
        }
    }

    private String generateObjectNameFile() {
        return UUID.randomUUID() + "-" + LocalDateTime.now();
    }
}