package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.model.Employee;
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


    public Employee create(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee updateByName(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee addSkillToEmployee(Long employeeId, Long skillId) {
        var employee = employeeRepository.findById(employeeId).orElseThrow(() -> new RuntimeException("Employee not found with id:" + employeeId));
        var skill = skillService.findById(skillId);

        employee.getSkill().add(skill);
        return employeeRepository.save(employee);

    }

    public Employee addTrainingToEmployee(Long employeeId, Long trainingId) {
        var employee = employeeRepository.findById(employeeId).orElseThrow(() -> new RuntimeException("Employee not found with id:" + employeeId));
        var training = trainingService.findById(trainingId);

        employee.getTraining().add(training);
        return employeeRepository.save(employee);
    }

    public Employee findById(Long employeeId) {
        return employeeRepository.findById(employeeId).orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));
    }

    public List<Employee> findByName(String name) {
        List<Employee> employees = employeeRepository.findByName(name);
        if (employees.isEmpty()) {
            throw new RuntimeException("No employee found with name: " + name);
        }
        return employees;
    }

    public List<Employee> findEmployeesBySkillId(Long skillId) {
        List<Employee> employees = employeeRepository.findBySkillId(skillId);
        if (employees.isEmpty()) {
            throw new RuntimeException("No employee found with id: " + skillId);
        }
        return employees;
    }

    public List<Employee> findEmployeesByTrainingId(Long trainingId) {
        List<Employee> employees = employeeRepository.findByTrainingId(trainingId);
        if (employees.isEmpty()) {
            throw new RuntimeException("No employee found with id: " + trainingId);
        }
        return employees;
    }


    public void deleteById(Long employeeId) {
        employeeRepository.deleteById(employeeId);
    }
}
