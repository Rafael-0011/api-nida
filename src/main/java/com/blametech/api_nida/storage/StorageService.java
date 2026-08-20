package com.blametech.api_nida.storage;

import com.blametech.api_nida.model.dto.req.FileUploadDtoReq;

public interface StorageService {
    void uploadFile(FileUploadDtoReq file);
    void updateFile(FileUploadDtoReq file);
    void removeFile(String objectName);
}
