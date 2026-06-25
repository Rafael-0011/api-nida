package com.blametech.api_nida.shared.mapper;

import com.blametech.api_nida.model.FileEntity;
import com.blametech.api_nida.model.UserEntity;
import com.blametech.api_nida.model.dto.req.FileUpdateDtoReq;
import com.blametech.api_nida.model.dto.req.FileUploadDtoReq;
import com.blametech.api_nida.model.dto.req.UserUpdateDtoReq;

public class FileMapper {
    private FileMapper() {}

    public static FileEntity toFileEntity(FileUploadDtoReq dto) {
        return FileEntity.builder()
                .originalName(dto.fileName())
                .objectName(dto.objectName())
                .contentType(dto.mimeType())
                .fileSize(dto.size())
                .build();
    }

    public static void toFileEntity(FileEntity entity, FileUpdateDtoReq dto) {
        entity.setOriginalName(dto.fileName());
        entity.setObjectName(dto.objectName());
        entity.setContentType(dto.mimeType());
        entity.setFileSize(dto.size());
    }
}
