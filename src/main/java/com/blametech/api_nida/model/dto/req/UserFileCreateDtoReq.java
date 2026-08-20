package com.blametech.api_nida.model.dto.req;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record UserFileCreateDtoReq(
        @NotNull UUID userId,
        @NotNull UUID fileId,
        Short typeId,
        Short statusId,
        Short stageId
) {
}

