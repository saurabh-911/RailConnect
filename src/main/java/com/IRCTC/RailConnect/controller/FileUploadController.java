package com.IRCTC.RailConnect.controller;

import com.IRCTC.RailConnect.dto.ErrorResponse;
import com.IRCTC.RailConnect.dto.FileMetaDataResponse;
import com.IRCTC.RailConnect.dto.TrainImageDataWithResource;
import com.IRCTC.RailConnect.entity.FileMetaData;
import com.IRCTC.RailConnect.service.FileMetaDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;

@RestController
@RequestMapping("/file")
public class FileUploadController {

    @Autowired
    private FileMetaDataService fileMetaDataService;

    @PostMapping("/trains/{trainNumber}/image-upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file,@PathVariable String trainNumber) throws IOException {

        if(file.getContentType().toLowerCase().startsWith("image/")) {
            FileMetaDataResponse responseMetaData = fileMetaDataService.uploadFile(file, trainNumber);
            return new ResponseEntity<>(responseMetaData, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(new ErrorResponse("The file is not an Image", "403", false), HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/trains/{trainNumber}/image-serve")
    public ResponseEntity<Resource> serveImage(@PathVariable String trainNumber) throws MalformedURLException {
        TrainImageDataWithResource serve = fileMetaDataService.serve(trainNumber);
        return ResponseEntity.ok().
                contentType(MediaType.parseMediaType(serve.fileMetaData().getFileType()))
                .body(serve.resource());
    }
}

//@RestController
//@RequestMapping("/file")
//public class FileUploadController {
//
//    @Value("${file.upload.folder}")
//    private String folder;
//
//    @Autowired
//    private FileMetaDataService fileMetaDataService;
//
//
//    @PostMapping("/upload")
//    public ResponseEntity<FileMetaData> uploadFile(@RequestParam("file")MultipartFile file) throws IOException {
//
//        if(file.isEmpty()) throw new IllegalArgumentException("File is empty");
//
//        // 1. Get Necessary Details from the file ----> (ipStream + orgName)
//        InputStream inputStream = file.getInputStream();
//        String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
//
//        // 2. Create Folder to store file (in local) ----> (folderName + isExists + create)
//
//        if(!Files.exists(Paths.get(folder))){  // if folder doesn't exist, then create it
//            System.out.println("Creating Folder...");
//            Files.createDirectories(Paths.get(folder));
//        }
//
//        // 3. Create Distinct file Name with path (with folderName) ----> (folderName + UUID + fileName)
////        String fileName = folder + "_" + UUID.randomUUID()  + "_" + originalFilename;                            Use Helper
////                           uploads_1000_fileName.ext (don't UUID after filename: file.pdf_1000 (wrong))
//
////        assert originalFilename != null;
//        String fileName = Helper.getFilePathName(folder, originalFilename);
//
//        // 4. Copy the file in folder  ----> (kisse, kaha, kaise)
//        Files.copy(inputStream, Paths.get(fileName), StandardCopyOption.REPLACE_EXISTING);
//
//        // 5. Creating MetaData (Entity) // Save entity (not DTO)
//        FileMetaData fileMetaData = new FileMetaData();
//
//        fileMetaData.setFileId(UUID.randomUUID().toString());
//        fileMetaData.setFileName(fileName);
//        fileMetaData.setFileSize(file.getSize());   // file.getSize() gives the size of the file in bytes
//        fileMetaData.setFileType(file.getContentType());
//
//        // 6. Saving to Database
//        FileMetaData responseMetaData = fileMetaDataService.uploadMetaDataToDatabase(fileMetaData);
//
//        // 7. Now Create Response DTO and return it to Client (with status code)
//
//        return new ResponseEntity<>(responseMetaData, HttpStatus.CREATED);
//    }
//}


//GPT VERSION


//@Service
//public class FileUploadService {
//
//    @Value("${train.image.folder.path}")
//    private String folderPath;
//
//    @Autowired
//    private FileUploadRepository fileRepo;
//
//    public ImageMetaDataResponse upload(MultipartFile file) {
//
//        if (file.isEmpty()) {
//            throw new IllegalArgumentException("File is empty");
//        }
//
//        try {
//            String originalFilename = file.getOriginalFilename();
//            String cleanFileName = FileNameHelper.createFileName(folderPath, originalFilename);
//
//            Path uploadPath = Paths.get(folderPath);
//
//            if (!Files.exists(uploadPath)) {
//                Files.createDirectories(uploadPath);
//            }
//
//            Path filePath = uploadPath.resolve(cleanFileName);
//
//            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
//
//            // Save entity (not DTO)
//            FileEntity entity = new FileEntity();
//            entity.setId(UUID.randomUUID().toString());
//            entity.setFileName(cleanFileName);
//            entity.setFileType(file.getContentType());
//            entity.setSize(file.getSize());
//
//            fileRepo.save(entity);
//
//            // Response DTO
//            ImageMetaDataResponse resp = new ImageMetaDataResponse();
//            resp.setFileID(entity.getId());
//            resp.setFileName(entity.getFileName());
//            resp.setFileSize(entity.getSize());
//            resp.setFileType(entity.getFileType());
//
//            return resp;
//
//        } catch (IOException e) {
//            throw new RuntimeException("File upload failed", e);
//        }
//    }
//}


//public class FileNameHelper {
//
//    public static String createFileName(String originalFilename) {
//
//        String extension = getExtension(originalFilename);
//
//        return System.currentTimeMillis() + "_" + UUID.randomUUID() + extension;
//    }
//
//    private static String getExtension(String filename) {
//        if (filename == null || !filename.contains(".")) {
//            return "";
//        }
//        return filename.substring(filename.lastIndexOf("."));
//    }
//}

//String originalFilename = file.getOriginalFilename();
//
//String extension = "";
//
//if (originalFilename != null && originalFilename.contains(".")) {
//extension = originalFilename.substring(originalFilename.lastIndexOf("."));
//        }

// String Already Provides this (even better)
//String extension = StringUtils.getFilenameExtension(originalFilename);
//String finalName = UUID.randomUUID() + "." + ext;