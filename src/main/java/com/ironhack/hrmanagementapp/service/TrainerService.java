package com.ironhack.hrmanagementapp.service;


import com.ironhack.hrmanagementapp.model.Trainer;
import com.ironhack.hrmanagementapp.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainerService {

    private final TrainerRepository trainerRepository;

    public TrainerService(TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    public List<Trainer> findAll() {
        return trainerRepository.findAll();
    }

    public Trainer save(Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    public Trainer findTrainerById(Long trainerId) {
        return trainerRepository.findById(trainerId).orElseThrow(() -> new RuntimeException("Skill not found with id: " + trainerId));
    }

    public List<Trainer> findByName(String name) {
        List<Trainer> trainers = trainerRepository.findByName(name);
        if (trainers.isEmpty()) {
            throw new RuntimeException("No employee found with name: " + name);
        }
        return trainers;
    }

    public Trainer createTrainer(Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    public Trainer updateTrainerById(Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    public void deleteTrainerById(Long trainerId) {
        trainerRepository.deleteById(trainerId);
    }
}
