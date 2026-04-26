package com.IRCTC.RailConnect.dto;

import java.time.LocalDateTime;

public record TrainImageResponse(
        String fileId,
        String fileName,
        String fileType,
        String url,
        String size,
        LocalDateTime uploadedAt
) {
    public static TrainImageResponse fromFileMetaData(String url, String fileId, String fileName, String fileType, long size, LocalDateTime uploadedAt) {
        return new TrainImageResponse(fileId, fileName, fileType, url, size, uploadedAt);
    }
}
