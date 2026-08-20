package com.blametech.api_nida.model.dto.req;

import java.util.List;
import java.util.UUID;

public record UserFileDtoReq(
        UUID idUser,
        List<FileUploadDtoReq> listFiles
) {
}
