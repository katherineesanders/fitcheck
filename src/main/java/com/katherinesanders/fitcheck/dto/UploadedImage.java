package com.katherinesanders.fitcheck.dto;

import java.time.LocalDateTime;

public record UploadedImage(
    Long id,
    String fileName,
    String fileUrl,
    String contentType,
    long sizeInBytes,
    LocalDateTime uploadedAt
) {}