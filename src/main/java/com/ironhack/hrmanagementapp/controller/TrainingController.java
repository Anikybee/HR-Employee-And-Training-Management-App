package com.ironhack.hrmanagementapp.controller;

import com.ironhack.hrmanagementapp.model.Training;
import com.ironhack.hrmanagementapp.service.TrainingService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/trainings")
public class TrainingController {

    private final TrainingService trainingService;

    public TrainingController(TrainingService trainingService) {
        this.trainingService = trainingService;
    }

    @GetMapping
    public List<Training> getAllTraining(){
        return trainingService.findAllTrainings();
    }

    @GetMapping("/id/{id}") //Works
    public Training findById(@PathVariable Long id){
        return trainingService.findById(id);
    }

    @GetMapping("/name/{name}") //Works
    public List<Training> findTrainingByName(@PathVariable String name){
        return trainingService.findByName(name);
    }

    @GetMapping("/trainer/id/{id}") //Works
    public List<Training> findTrainingByTrainerId(@PathVariable Long id){
        return trainingService.findByTrainerId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Training create(@RequestBody Training training){
        return trainingService.createTraining(training);
    }

    @PutMapping("/{id}")
    public Training updateById(@PathVariable Long id, @RequestBody Training training){
        return trainingService.updateTrainingById(training);
    }

    @PatchMapping("/{trainingId}/add/trainer/{trainerId}")
    public Training addTrainerToTraining(@PathVariable Long trainingId, @PathVariable Long trainerId){
        return trainingService.addTrainerToTraining(trainingId, trainerId);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus (HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id){
        trainingService.deleteById(id);
    }


}
