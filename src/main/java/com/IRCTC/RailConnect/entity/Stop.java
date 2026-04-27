package com.IRCTC.RailConnect.entity;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Stop {
    private String trainNumber;
    private String stationCode;
    private String arrivalTime;
    private String departureTime;
    private int platform;
}
