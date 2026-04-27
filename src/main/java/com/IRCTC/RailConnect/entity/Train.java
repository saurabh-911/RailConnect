package com.IRCTC.RailConnect.entity;

import com.IRCTC.RailConnect.validation.ValidCoach;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Train {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String trainNumber;
    private String trainName;
    private Integer coaches;
    private String trainType;
    private Integer totalDistance;
    private Integer totalTravelTime;

    @ManyToOne
    @JoinColumn(name = "source_station_id")
    private String sourceStation;

    @ManyToOne
    @JoinColumn(name = "destination_station_id")
    private String destinationStation;

    private String arrivalTime;
    private String departureTime;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "image_id")
    private FileMetaData fileMetaData;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "train_station",
            joinColumns = @JoinColumn(name = "train_number"),
            inverseJoinColumns = @JoinColumn(name = "station_code"))
    private List<Station> stations;

    // routes...

    // schedules...
}
