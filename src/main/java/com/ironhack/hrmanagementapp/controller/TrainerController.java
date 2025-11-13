package com.ironhack.hrmanagementapp.controller;

import com.ironhack.hrmanagementapp.model.Trainer;
import com.ironhack.hrmanagementapp.service.TrainerService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/trainers")
public class TrainerController {

    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @GetMapping
    public List<Trainer> getAllTrainers() {
        return trainerService.findAll();
    }


    @GetMapping("/id/{id}")
    public Trainer findById(@PathVariable Long id) {
    return trainerService.findTrainerById(id);
    }

    @GetMapping("/name/{name}")
    public List<Trainer> findByName(@PathVariable String name) {
        return trainerService.findByName(name);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Trainer create(@RequestBody Trainer trainer) {
        return trainerService.createTrainer(trainer);
    }

    @PutMapping("/{id}")
    public Trainer updateById(@PathVariable Long id, @Validated @RequestBody Trainer trainer) {
        return trainerService.updateTrainerById(trainer);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus (HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        trainerService.deleteTrainerById(id);
    }
}
