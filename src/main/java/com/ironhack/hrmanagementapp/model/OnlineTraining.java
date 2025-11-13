package com.ironhack.hrmanagementapp.model;

import com.ironhack.hrmanagementapp.enums.TrainingMode;
import com.ironhack.hrmanagementapp.enums.TrainingStatus;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@DiscriminatorValue("ONLINE")
public class OnlineTraining extends Training {

    private String trainingMaterial;
    private String trainingStyle;

    @Override
    public String toString() {
        return "OnlineTraining{" +
                "trainingMaterial='" + trainingMaterial + '\'' +
                ", trainingStyle='" + trainingStyle + '\'' +
                "} " + super.toString();
    }

    public OnlineTraining() {
    }

    public OnlineTraining(String trainingName, String description, TrainingStatus trainingStatus,
                          int durationWeeks, TrainingMode trainingMode, String trainingMaterial, String trainingStyle) {
        super(trainingName, description, trainingStatus, durationWeeks, trainingMode);
        this.trainingMaterial = trainingMaterial;
        this.trainingStyle = trainingStyle;
    }
}
