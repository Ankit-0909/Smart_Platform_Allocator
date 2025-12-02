package com.example.smarttrain.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class DelayInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long trainId;
    private LocalDateTime newArrival;
    private LocalDateTime newDeparture;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTrainId() {
        return trainId;
    }

    public void setTrainId(Long trainId) {
        this.trainId = trainId;
    }

    public LocalDateTime getNewArrival() {
        return newArrival;
    }

    public void setNewArrival(LocalDateTime newArrival) {
        this.newArrival = newArrival;
    }

    public LocalDateTime getNewDeparture() {
        return newDeparture;
    }

    public void setNewDeparture(LocalDateTime newDeparture) {
        this.newDeparture = newDeparture;
    }
}