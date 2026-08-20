package com.blametech.api_nida.shared.mapper;

import com.blametech.api_nida.model.UserFileEntity;
import com.blametech.api_nida.model.dto.req.UserFileCreateDtoReq;
import com.blametech.api_nida.model.dto.res.UserFileDtoRes;

public class UserFileMapper {

    private UserFileMapper() {}

    public static UserFileEntity toEntity(UserFileCreateDtoReq dto) {
        return UserFileEntity.builder()
                .userId(dto.userId())
                .fileId(dto.fileId())
                .typeId(dto.typeId())
                .statusId(dto.statusId())
                .stageId(dto.stageId())
                .build();
    }

    public static UserFileDtoRes toRes(UserFileEntity e) {
        return new UserFileDtoRes(
                e.getId(),
                e.getUserId(),
                e.getFileId(),
                e.getTypeId(),
                e.getStatusId(),
                e.getStageId()
        );
    }
}

