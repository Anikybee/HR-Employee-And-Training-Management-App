package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.exception.ResourceNotFoundException;
import com.ironhack.hrmanagementapp.model.Employee;
import com.ironhack.hrmanagementapp.model.Enrollment;
import com.ironhack.hrmanagementapp.model.Training;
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

    public EnrollmentService(EnrollmentRepository enrollmentRepository, EmployeeRepository employeeRepository,
                             TrainingRepository trainingRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.employeeRepository = employeeRepository;
        this.trainingRepository = trainingRepository;
    }

    public List<Enrollment> findAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment save(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    /**
     * Links an employee and a training to an existing enrollment.
     * An enrollment has exactly ONE employee and ONE training, so we set them
     * (not add to a list). Each lookup fails with a 404 if the id doesn't exist.
     */
    public Enrollment addEmployeeAndTrainingToEnrollment(Long enrollmentId, Long employeeId, Long trainingId) {
        Enrollment enrollment = findById(enrollmentId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", employeeId));
        Training training = trainingRepository.findById(trainingId)
                .orElseThrow(() -> new ResourceNotFoundException("Training", trainingId));

        enrollment.setEmployee(employee);
        enrollment.setTraining(training);
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment findById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", id));
    }

    public List<Enrollment> findByEmployeeId(Long employeeId) {
        return enrollmentRepository.findByEmployeeId(employeeId);
    }

    public List<Enrollment> findByTrainingId(Long trainingId) {
        return enrollmentRepository.findByTrainingId(trainingId);
    }

    public List<Enrollment> findByEmployeeIdAndTrainingId(Long employeeId, Long trainingId) {
        return enrollmentRepository.findByEmployeeIdAndTrainingId(employeeId, trainingId);
    }

    public void deleteById(Long enrollmentId) {
        if (!enrollmentRepository.existsById(enrollmentId)) {
            throw new ResourceNotFoundException("Enrollment", enrollmentId);
        }
        enrollmentRepository.deleteById(enrollmentId);
    }
}
