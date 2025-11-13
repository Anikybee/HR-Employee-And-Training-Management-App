package com.ironhack.hrmanagementapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ironhack.hrmanagementapp.enums.TrainingMode;
import com.ironhack.hrmanagementapp.enums.TrainingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity (name = "training")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "dtype")
public class Training {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;

    @Enumerated(EnumType.STRING)
    private TrainingMode trainingMode;

    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private TrainingStatus trainingStatus;
    private int durationWeeks;
    private String location;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "training_trainer",
            joinColumns = @JoinColumn(name = "training_id"),
            inverseJoinColumns = @JoinColumn( name = "trainer_id")
    )
    private Set<Trainer> trainer =  new HashSet<>();


    @ManyToMany(mappedBy = "training", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JsonIgnore
    private Set<Employee> employee = new HashSet<>();


    @OneToMany(mappedBy = "training", cascade =  CascadeType.ALL)
    @JsonIgnore
    private Set<Enrollment> enrollments =  new HashSet<>();



    public Training addTrainer(Trainer trainer){
        this.trainer.add(trainer);
        return this;
    }

    public Training(String name, String description, LocalDate startDate,
                    LocalDate endDate, TrainingStatus trainingStatus,
                    int durationWeeks, String location, TrainingMode trainingMode) {
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.trainingStatus = trainingStatus;
        this.durationWeeks = durationWeeks;
        this.location = location;
        this.trainingMode = trainingMode;
    }

    public Training(String name, String description, TrainingStatus trainingStatus, int durationWeeks, TrainingMode trainingMode) {
        this.name = name;
        this.description = description;
        this.trainingStatus = trainingStatus;
        this.durationWeeks = durationWeeks;
        this.trainingMode = trainingMode;
    }

    public Training(){
    }

    public void add(Object training) {
    }
}
