package com.blametech.api_nida.model.dto.res;

import java.util.UUID;

public record ApplicationsFindDtoRes(
        UUID id,
        UUID userId,
        UUID vacancyId,
        Short stageId,
        String description
) {
}

