package com.IRCTC.RailConnect.dto;

import com.IRCTC.RailConnect.entity.FileMetaData;
import org.springframework.core.io.Resource;

public record TrainImageDataWithResource(
        FileMetaData fileMetaData,
        Resource resource
) {
}
