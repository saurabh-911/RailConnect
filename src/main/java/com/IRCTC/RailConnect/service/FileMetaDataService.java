package com.IRCTC.RailConnect.service;

import com.IRCTC.RailConnect.configuration.AppConstants;
import com.IRCTC.RailConnect.dto.FileMetaDataResponse;
import com.IRCTC.RailConnect.dto.TrainImageDataWithResource;
import com.IRCTC.RailConnect.dto.TrainImageResponse;
import com.IRCTC.RailConnect.entity.FileMetaData;
import com.IRCTC.RailConnect.entity.Train;
import com.IRCTC.RailConnect.exception.ResourceNotFoundException;
import com.IRCTC.RailConnect.helper.Helper;
import com.IRCTC.RailConnect.repository.FileMetaDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileMetaDataService {

    @Value("${file.upload.folder}")
    private String folder;

    @Autowired
    private TrainService trainService;

    public FileMetaDataResponse uploadFile(MultipartFile file, String trainNumber) throws IOException {

        // 1. Validate
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        Train train = trainService.getTrainById(trainNumber);

        // 2. Prepare file details
        String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());

        // 3. Ensure folder exists
        if (!Files.exists(Paths.get(folder))) {
            Files.createDirectories(Paths.get(folder));
        }

        // 4. Generate unique file path
        String fileName = Helper.getFilePathName(folder, originalFilename);

        // 5. Save file to disk
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, Paths.get(fileName), StandardCopyOption.REPLACE_EXISTING);
        }

        // 6. Create new FileMetaData
        FileMetaData newFile = new FileMetaData();
        newFile.setFileId(UUID.randomUUID().toString());
        newFile.setFileName(fileName);
        newFile.setFileType(file.getContentType());
        newFile.setFileSize(file.getSize());

        // 7. 🔥 Break old relation (triggers orphanRemoval)
        if (train.getFileMetaData() != null) {
            train.setFileMetaData(null);
        }

        // 8. Set new relation (both sides)
        train.setFileMetaData(newFile);
        newFile.setTrain(train);

        // 9. ✅ Save ONLY train (cascade handles fileMetaData)
        Train savedTrain = trainService.addTrain(train);

        // 10. Get saved file
        FileMetaData savedFile = savedTrain.getFileMetaData();

        // 11. Build response
        FileMetaDataResponse response = new FileMetaDataResponse();
        response.setFileId(savedFile.getFileId());
        response.setFileName(savedFile.getFileName());
        response.setFileSize(savedFile.getFileSize());
        response.setUploadedAt(savedFile.getUploadedAt());

        return response;
    }

    public TrainImageDataWithResource serve(String trainNumber) throws MalformedURLException {
        Train train = trainService.getTrainById(trainNumber);
        FileMetaData fileMetaData = train.getFileMetaData();

        // 1. Check if the object itself is null
        // 2. Check if the specific field is missing
        if (fileMetaData == null || fileMetaData.getFileName() == null || fileMetaData.getFileName().isEmpty()) {
            throw new ResourceNotFoundException("Metadata or Image not found for train number: " + trainNumber);
        }
        Path path = Paths.get(fileMetaData.getFileName());

        if(!Files.exists(path)){
            throw new ResourceNotFoundException("File not found on disk");
        }
        UrlResource urlResource = new UrlResource(path.toUri());

        return new TrainImageDataWithResource(fileMetaData, urlResource);
    }}