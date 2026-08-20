package com.blametech.api_nida.shared.mapper;

import com.blametech.api_nida.model.PermissionEntity;
import com.blametech.api_nida.model.dto.res.PermissionDtoRes;

public class PermissionMapper {
    private PermissionMapper() {}

    public static PermissionDtoRes toRes(PermissionEntity e) {
        return new PermissionDtoRes(e.getId(), e.getName());
    }
}

