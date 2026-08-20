package com.blametech.api_nida.shared.mapper;

import com.blametech.api_nida.model.RoleEntity;
import com.blametech.api_nida.model.dto.res.RoleDtoRes;

public class RoleMapper {
    private RoleMapper() {}

    public static RoleDtoRes toRoleRes(RoleEntity e) {
        return new RoleDtoRes(e.getId());
    }
}

