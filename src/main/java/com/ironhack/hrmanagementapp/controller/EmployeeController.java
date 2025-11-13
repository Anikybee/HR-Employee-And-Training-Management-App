package com.ironhack.hrmanagementapp.controller;

import com.ironhack.hrmanagementapp.model.Employee;
import com.ironhack.hrmanagementapp.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> findAllEmployees(){
        return employeeService.findAllEmployees();
    }

    @GetMapping("/id/{id}")
    public Employee findById(@PathVariable Long id){
        return employeeService.findById(id);
    }

    @GetMapping("/name/{name}")
    public List<Employee> findByName(@PathVariable String name){
        return employeeService.findByName(name);
    }

    //    get all employee that have a certain skill by ID
    @GetMapping("/skill/id/{skillId}")
    public List<Employee> findBySkillId(@PathVariable Long skillId){
        return employeeService.findEmployeesBySkillId(skillId);
    }

    //    get all employee that have a certain training by ID
    @GetMapping("/training/id/{trainingId}")
    public List<Employee> findByTrainingId(@PathVariable Long trainingId){
        return employeeService.findEmployeesByTrainingId(trainingId);
    }

    //Create a new Employee
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@RequestBody Employee employee) {
        return employeeService.save(employee);
    }


    //Update an Employee
    @PutMapping("/{name}")
    public Employee updateByName(@PathVariable String name, @Validated @RequestBody Employee employee){
        return employeeService.updateByName(employee);
    }

    //    add a skill to an employee
    @PatchMapping("/{employeeId}/add/skill/{skillId}")
    public Employee addSkillToEmployee(@PathVariable Long employeeId, @PathVariable Long skillId){
        return employeeService.addSkillToEmployee(employeeId, skillId);
    }

    //    add a training to an employee - Works
    @PatchMapping("/{employeeId}/add/training/{trainingId}")
    public Employee addTrainingToEmployee(@PathVariable Long employeeId, @PathVariable Long trainingId){
        return employeeService.addTrainingToEmployee(employeeId, trainingId);
    }

    //Delete Employee by ID - Works
    @DeleteMapping("/{id}")
    @ResponseStatus (HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        employeeService.deleteById(id);
    }


}
