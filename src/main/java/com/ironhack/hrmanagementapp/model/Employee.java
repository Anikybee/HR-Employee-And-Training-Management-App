package com.ironhack.hrmanagementapp.model;



import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ironhack.hrmanagementapp.enums.EmployeeStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;


@Setter
@Getter
@Entity (name = "employee")
public class Employee {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private LocalDate startDate;
    private String position;
    private String department;
    private int serviceDuration;
    private Boolean isEligible;

    @Enumerated(EnumType.STRING)
    private EmployeeStatus employeeStatus;


    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "employee_skills",
            joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn( name = "skill_id")
    )
    private Set<Skill> skill =  new HashSet<>();


    @ManyToMany(fetch = FetchType.EAGER)
    @JsonIgnore
    @JoinTable(
            name = "employee_training",
            joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn( name = "training_id")
    )
    private Set<Training> training =  new HashSet<>();

    //One employee can have many enrollment
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Enrollment> enrollment =  new HashSet<>();


    public Employee addSkill(Skill skill){
        this.skill.add(skill);
        return this;
    }

    public Employee addTraining(Training training){
        this.training.add(training);
        return this;
    }

    public Employee addEnrollment(Enrollment enrollment){
        this.enrollment.add(enrollment);
        return this;
    }


    public Employee() {
    }

    public Employee(String name, String email,
                    LocalDate startDate, String department, String position,
                    int serviceDuration, Boolean isEligible, EmployeeStatus employeeStatus) {
        this.name = name;
        this.email = email;
        this.startDate = startDate;
        this.department = department;
        this.position = position;
        this.serviceDuration = serviceDuration;
        this.isEligible = isEligible;
        this.employeeStatus = employeeStatus;
    }


    public void add(Object employee) {
    }
}

