package com.ironhack.hrmanagementapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ironhack.hrmanagementapp.enums.EnrollmentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
@Entity
@Table (name = "enrollment")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Many Enrollment belongs to one employee
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "training_id")
    private Training training;

    private LocalDate enrollmentDate;

    @Enumerated(EnumType.STRING)
    private EnrollmentStatus enrollmentStatus;


    public Enrollment addEmployee(Employee employee){
        this.employee.add(employee);
        return this;
    }

    public Enrollment() {}

    public Enrollment(LocalDate enrollmentDate,
                      EnrollmentStatus enrollmentStatus) {
        this.enrollmentDate = enrollmentDate;
        this.enrollmentStatus = enrollmentStatus;
    }






}
