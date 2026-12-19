package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.exception.ResourceNotFoundException;
import com.ironhack.hrmanagementapp.model.Employee;
import com.ironhack.hrmanagementapp.model.Skill;
import com.ironhack.hrmanagementapp.model.Training;
import com.ironhack.hrmanagementapp.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final SkillService skillService;
    private final TrainingService trainingService;

    public EmployeeService(EmployeeRepository employeeRepository, SkillService skillService, TrainingService trainingService) {
        this.employeeRepository = employeeRepository;
        this.skillService = skillService;
        this.trainingService = trainingService;
    }

    public List<Employee> findAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    /**
     * Replaces the employee with the given id. We take the id from the URL,
     * not the request body, so a client can't accidentally create a new
     * employee (body without id) or overwrite a different one.
     */
    public Employee update(Long employeeId, Employee employee) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new ResourceNotFoundException("Employee", employeeId);
        }
        employee.setId(employeeId);
        return employeeRepository.save(employee);
    }

    public Employee addSkillToEmployee(Long employeeId, Long skillId) {
        Employee employee = findById(employeeId);
        Skill skill = skillService.findById(skillId);
        employee.addSkill(skill);
        return employeeRepository.save(employee);
    }

    public Employee addTrainingToEmployee(Long employeeId, Long trainingId) {
        Employee employee = findById(employeeId);
        Training training = trainingService.findById(trainingId);
        employee.addTraining(training);
        return employeeRepository.save(employee);
    }

    public Employee findById(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", employeeId));
    }

    // Searches return an empty list when nothing matches; that's a valid
    // answer ("no results"), not an error.
    public List<Employee> findByName(String name) {
        return employeeRepository.findByName(name);
    }

    public List<Employee> findEmployeesBySkillId(Long skillId) {
        return employeeRepository.findBySkillId(skillId);
    }

    public List<Employee> findEmployeesByTrainingId(Long trainingId) {
        return employeeRepository.findByTrainingId(trainingId);
    }

    public void deleteById(Long employeeId) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new ResourceNotFoundException("Employee", employeeId);
        }
        employeeRepository.deleteById(employeeId);
    }
}
