package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.exception.ResourceNotFoundException;
import com.ironhack.hrmanagementapp.model.Employee;
import com.ironhack.hrmanagementapp.model.Enrollment;
import com.ironhack.hrmanagementapp.model.Training;
import com.ironhack.hrmanagementapp.repository.EmployeeRepository;
import com.ironhack.hrmanagementapp.repository.EnrollmentRepository;
import com.ironhack.hrmanagementapp.repository.TrainingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests: the repositories are replaced by Mockito mocks, so these tests
 * check only the logic inside EnrollmentService. No database, very fast.
 */
@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;
    @Mock
    private EmployeeRepository employeeRepository;
    @Mock
    private TrainingRepository trainingRepository;

    @InjectMocks
    private EnrollmentService enrollmentService;

    @Test
    void addEmployeeAndTraining_setsBothOnTheEnrollment() {
        // Arrange
        Enrollment enrollment = new Enrollment();
        Employee employee = new Employee();
        Training training = new Training();
        when(enrollmentRepository.findById(1L)).thenReturn(Optional.of(enrollment));
        when(employeeRepository.findById(2L)).thenReturn(Optional.of(employee));
        when(trainingRepository.findById(3L)).thenReturn(Optional.of(training));
        when(enrollmentRepository.save(any(Enrollment.class))).thenAnswer(call -> call.getArgument(0));

        // Act
        Enrollment result = enrollmentService.addEmployeeAndTrainingToEnrollment(1L, 2L, 3L);

        // Assert: this is the bug that existed before - nothing was actually set
        assertThat(result.getEmployee()).isSameAs(employee);
        assertThat(result.getTraining()).isSameAs(training);
    }

    @Test
    void addEmployeeAndTraining_unknownEmployee_throwsNotFound_andSavesNothing() {
        when(enrollmentRepository.findById(1L)).thenReturn(Optional.of(new Enrollment()));
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> enrollmentService.addEmployeeAndTrainingToEnrollment(1L, 99L, 3L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Employee not found with id: 99");

        verify(enrollmentRepository, never()).save(any());
    }

    @Test
    void findById_unknownId_throwsNotFound() {
        when(enrollmentRepository.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> enrollmentService.findById(42L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void deleteById_unknownId_throwsNotFound() {
        when(enrollmentRepository.existsById(42L)).thenReturn(false);

        assertThatThrownBy(() -> enrollmentService.deleteById(42L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(enrollmentRepository, never()).deleteById(any());
    }
}
