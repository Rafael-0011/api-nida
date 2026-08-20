package com.blametech.api_nida.shared.mapper;

import com.blametech.api_nida.model.ApplicationsEntity;
import com.blametech.api_nida.model.dto.req.ApplicationsCreateDtoReq;
import com.blametech.api_nida.model.dto.res.ApplicationsFindDtoRes;

public class ApplicationsMapper {
    private ApplicationsMapper() {}

    public static ApplicationsEntity toEntity(ApplicationsCreateDtoReq dto) {
        return ApplicationsEntity.builder()
                .userId(dto.userId())
                .vacancyId(dto.vacancyId())
                .stageId(dto.stageId())
                .description(dto.description())
                .build();
    }

    public static ApplicationsFindDtoRes toRes(ApplicationsEntity e) {
        return new ApplicationsFindDtoRes(
                e.getId(),
                e.getUserId(),
                e.getVacancyId(),
                e.getStageId(),
                e.getDescription()
        );
    }
}

