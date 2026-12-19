package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.exception.ResourceNotFoundException;
import com.ironhack.hrmanagementapp.model.Employee;
import com.ironhack.hrmanagementapp.model.Skill;
import com.ironhack.hrmanagementapp.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;
    @Mock
    private SkillService skillService;
    @Mock
    private TrainingService trainingService;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void update_usesTheIdFromTheUrl_notFromTheBody() {
        Employee changes = new Employee();
        changes.setId(999L);          // a wrong/different id in the request body
        changes.setName("Updated Name");
        when(employeeRepository.existsById(5L)).thenReturn(true);
        when(employeeRepository.save(any(Employee.class))).thenAnswer(call -> call.getArgument(0));

        Employee saved = employeeService.update(5L, changes);

        assertThat(saved.getId()).isEqualTo(5L);
        assertThat(saved.getName()).isEqualTo("Updated Name");
    }

    @Test
    void update_unknownEmployee_throwsNotFound() {
        when(employeeRepository.existsById(5L)).thenReturn(false);

        assertThatThrownBy(() -> employeeService.update(5L, new Employee()))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(employeeRepository, never()).save(any());
    }

    @Test
    void addSkillToEmployee_addsTheSkill() {
        Employee employee = new Employee();
        Skill skill = new Skill("java", "Writes Java code");
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(skillService.findById(7L)).thenReturn(skill);
        when(employeeRepository.save(employee)).thenReturn(employee);

        Employee result = employeeService.addSkillToEmployee(1L, 7L);

        assertThat(result.getSkill()).containsExactly(skill);
    }

    @Test
    void findByName_noMatches_returnsEmptyList_insteadOfError() {
        when(employeeRepository.findByName("nobody")).thenReturn(List.of());

        assertThat(employeeService.findByName("nobody")).isEmpty();
    }
}
