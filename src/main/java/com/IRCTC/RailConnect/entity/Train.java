package com.IRCTC.RailConnect.entity;

import com.IRCTC.RailConnect.validation.ValidCoach;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;

@Entity
public class Train {
    @Id
    private String trainNumber;
    private String trainName;
    private int coaches;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "image_id")
    private FileMetaData fileMetaData;

//    @ManyToMany(cascade = CascadeType.ALL)
//    @JoinTable(name = "train_station",
//            joinColumns = @JoinColumn(name = "train_number"),
//            inverseJoinColumns = @JoinColumn(name = "station_code"))
//    private List<Station> stations;


    public Train() {}

    public Train(String trainNumber, String trainName, int coaches, FileMetaData fileMetaData) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.coaches = coaches;
        this.fileMetaData = fileMetaData;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public int getCoaches() {
        return coaches;
    }

    public void setCoaches(int coaches) {
        this.coaches = coaches;
    }

    public FileMetaData getFileMetaData() {
        return fileMetaData;
    }

    public void setFileMetaData(FileMetaData fileMetaData) {
        this.fileMetaData = fileMetaData;
    }
}
