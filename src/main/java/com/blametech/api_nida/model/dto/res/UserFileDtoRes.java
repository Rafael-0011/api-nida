package com.blametech.api_nida.model.dto.res;

import java.util.UUID;

public record UserFileDtoRes(
        UUID id,
        UUID userId,
        UUID fileId,
        Short typeId,
        Short statusId,
        Short stageId
) {
}

