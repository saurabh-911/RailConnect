package com.IRCTC.RailConnect.dto;

import com.IRCTC.RailConnect.validation.ValidCoach;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class TrainDTO {

    @NotEmpty(message = "Train number cannot be empty")
    @Size(min = 5, max = 10, message = "Train number must be between 5 and 10 characters")
    @Pattern(regexp = "^[0-9]{5}$", message = "Train number must be exactly 5 digits")
    private String trainNumber;

    @Pattern(regexp="^[A-Za-z ]+$",message = "Train name must contain only letters and spaces")
    private String trainName;

    @ValidCoach
    private int coaches;

    // Constructors
    public TrainDTO() {}

    public TrainDTO(String trainNumber, String trainName, int coaches) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.coaches = coaches;
    }

    // Getters & Setters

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
}