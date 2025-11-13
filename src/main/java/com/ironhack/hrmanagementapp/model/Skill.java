package com.ironhack.hrmanagementapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;



import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity (name = "skill")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String name;
    private String skillDescription;


    @ManyToMany(mappedBy = "skill", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JsonIgnore
    private Set<Employee> employee = new HashSet<>();


    @Override
    public String toString() {
        return "Skill{" +
                "Id=" + Id +
                ", skillName='" + name + '\'' +
                ", skillDescription='" + skillDescription + '\'' +
                '}';
    }

    public Skill() {
    }

    public Skill(String name, String skillDescription) {
        this.name = name;
        this.skillDescription = skillDescription;
    }
}
