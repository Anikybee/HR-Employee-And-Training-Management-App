package com.ironhack.hrmanagementapp.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ironhack.hrmanagementapp.enums.TrainerAvailability;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Enumerated(EnumType.STRING)
    private TrainerAvailability availability;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "trainer")
    @JsonIgnore
    private Set<Training> training = new HashSet<>();

    @Override
    public String toString() {
        return "Trainer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", availability=" + availability +
                ", training=" + training +
                '}';
    }

    public Trainer() {
    }

    public Trainer(String name, TrainerAvailability availability) {
        this.name = name;
        this.availability = availability;
    }
}
