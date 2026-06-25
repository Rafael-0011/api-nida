package com.blametech.api_nida.model.dto.req;

import java.io.InputStream;

public record FileUpdateDtoReq(
        String fileName,
        String objectName,
        String mimeType,
        InputStream inputStream,
        long size
) {}