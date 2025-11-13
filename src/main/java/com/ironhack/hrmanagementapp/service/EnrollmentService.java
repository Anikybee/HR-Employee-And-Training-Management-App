package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.model.Enrollment;
import com.ironhack.hrmanagementapp.repository.EmployeeRepository;
import com.ironhack.hrmanagementapp.repository.EnrollmentRepository;
import com.ironhack.hrmanagementapp.repository.TrainingRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final EmployeeRepository employeeRepository;
    private final TrainingRepository trainingRepository;


    public EnrollmentService(EnrollmentRepository enrollmentRepository,  EmployeeRepository employeeRepository,
                             TrainingRepository trainingRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.employeeRepository = employeeRepository;
        this.trainingRepository = trainingRepository;
    }

    public List<Enrollment> findAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment create(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment save(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment addEmployeeAndTrainingToEnrollment(Long enrollmentId, Long employeeId, Long trainingId) {
        var enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow(() -> new RuntimeException("Enrollment not found with id:" + enrollmentId));
        var employee = employeeRepository.findById(employeeId);
        var training = trainingRepository.findById(trainingId);

        enrollment.getEmployee().add(employee);
        enrollment.getTraining().add(training);
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment findById(Long id) {
        return enrollmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found with id:" + id));
    }

    public List <Enrollment> findByEmployeeId(Long employeeId) {
        return enrollmentRepository.findByEmployeeId(employeeId);
    }

    public List <Enrollment> findByTrainingId(Long trainingId) {
        return enrollmentRepository.findByTrainingId(trainingId);
    }

    public List<Enrollment> findByEmployeeIdAndTrainingId(Long employeeId, Long trainingId) {
        return enrollmentRepository.findByEmployeeIdAndTrainingId(employeeId, trainingId);
    }

    public void deleteById(Long enrollmentId) {
        enrollmentRepository.deleteById(enrollmentId);
    }



}
