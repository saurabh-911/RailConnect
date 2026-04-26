package com.IRCTC.RailConnect.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "file_metadata")
public class FileMetaData {
    @Id
    private String fileId;
    private String fileName;
    private String fileType;
    private long fileSize;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime uploadedAt;

    @OneToOne(mappedBy = "fileMetaData")
    private Train train;

    // IMPORTANT TO GET DEFAULT + ALL_ARGS_CONSTRUCTOR
    public FileMetaData() {}

    public FileMetaData(String fileId, String fileName, String fileType, long fileSize, LocalDateTime uploadedAt, Train train) {
        this.fileId = fileId;
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileSize = fileSize;
        this.uploadedAt = uploadedAt;
        this.train = train;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

//    public void setUploadedAt() {
//        if (uploadedAt == null) {
//            uploadedAt = LocalDateTime.now();
//        }
//    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }
}
