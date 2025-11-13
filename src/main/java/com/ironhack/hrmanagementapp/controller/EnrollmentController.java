package com.ironhack.hrmanagementapp.controller;

import com.ironhack.hrmanagementapp.model.Enrollment;
import com.ironhack.hrmanagementapp.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public List<Enrollment> findAllEnrollments() {
       return enrollmentService.findAllEnrollments();
    }

    @GetMapping("/enrollment/id/{id}")
    public Enrollment findById(@PathVariable Long id) {
        return enrollmentService.findById(id);
    }

    @GetMapping ("employee/id/{id}")
    public List <Enrollment> findByEmployeeId(@PathVariable Long id) {
        return enrollmentService.findByEmployeeId(id);
    }

    @GetMapping("/training/id/{id}")
    public List<Enrollment> findByTrainingId(@PathVariable Long id) {
        return enrollmentService.findByTrainingId(id);
    }

    @GetMapping("/employee/{employeeId}/training/{trainingId}")
    public List<Enrollment> findByEmployeeIdAndTrainingId(@PathVariable Long employeeId, @PathVariable Long trainingId) {
        return enrollmentService.findByEmployeeIdAndTrainingId(employeeId, trainingId);
    }

    @PostMapping
    @ResponseStatus (HttpStatus.CREATED)
    public Enrollment createEnrollment(@RequestBody Enrollment enrollment) {
        return enrollmentService.save(enrollment);
    }

    @PatchMapping(("/{enrollmentId}/add/employee/{employeeId}/add/training/{trainingId}"))
    public Enrollment addEmployeeAndTraining(@PathVariable Long enrollmentId, @PathVariable Long employeeId, @PathVariable Long trainingId) {
        return enrollmentService.addEmployeeAndTrainingToEnrollment(enrollmentId, employeeId, trainingId);
    }


    @DeleteMapping("/delete/{id}")
    @ResponseStatus (HttpStatus.NO_CONTENT)
    public void deleteEnrollmentById(@PathVariable Long id) {
        enrollmentService.deleteById(id);
    }


}
