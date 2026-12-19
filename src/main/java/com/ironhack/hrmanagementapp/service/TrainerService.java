package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.exception.ResourceNotFoundException;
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
        return trainerRepository.findById(trainerId)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer", trainerId));
    }

    public List<Trainer> findByName(String name) {
        return trainerRepository.findByName(name);
    }

    public Trainer update(Long trainerId, Trainer trainer) {
        if (!trainerRepository.existsById(trainerId)) {
            throw new ResourceNotFoundException("Trainer", trainerId);
        }
        trainer.setId(trainerId);
        return trainerRepository.save(trainer);
    }

    public void deleteTrainerById(Long trainerId) {
        if (!trainerRepository.existsById(trainerId)) {
            throw new ResourceNotFoundException("Trainer", trainerId);
        }
        trainerRepository.deleteById(trainerId);
    }
}
