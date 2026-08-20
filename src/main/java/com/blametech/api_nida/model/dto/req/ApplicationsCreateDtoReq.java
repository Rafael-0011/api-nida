package com.blametech.api_nida.model.dto.req;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record ApplicationsCreateDtoReq(
        @NotNull UUID userId,
        @NotNull UUID vacancyId,
        Short stageId,
        String description
) {
}

