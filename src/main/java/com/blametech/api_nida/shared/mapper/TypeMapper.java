package com.blametech.api_nida.shared.mapper;

import com.blametech.api_nida.model.TypeEntity;
import com.blametech.api_nida.model.dto.res.TypeDtoRes;

public class TypeMapper {

    private TypeMapper() {}

    public static TypeDtoRes toTypeRes(TypeEntity e) {
        return new TypeDtoRes(e.getId(), e.getName());
    }
}

