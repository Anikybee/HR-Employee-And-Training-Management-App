package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.exception.ResourceNotFoundException;
import com.ironhack.hrmanagementapp.model.Trainer;
import com.ironhack.hrmanagementapp.model.Training;
import com.ironhack.hrmanagementapp.repository.TrainingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingService {

    private final TrainingRepository trainingRepository;
    private final TrainerService trainerService;

    public TrainingService(TrainingRepository trainingRepository, TrainerService trainerService) {
        this.trainingRepository = trainingRepository;
        this.trainerService = trainerService;
    }

    public List<Training> findAllTrainings() {
        return trainingRepository.findAll();
    }

    public Training save(Training training) {
        return trainingRepository.save(training);
    }

    public Training update(Long trainingId, Training training) {
        if (!trainingRepository.existsById(trainingId)) {
            throw new ResourceNotFoundException("Training", trainingId);
        }
        training.setId(trainingId);
        return trainingRepository.save(training);
    }

    public Training findById(Long trainingId) {
        return trainingRepository.findById(trainingId)
                .orElseThrow(() -> new ResourceNotFoundException("Training", trainingId));
    }

    public List<Training> findByName(String name) {
        return trainingRepository.findByName(name);
    }

    public List<Training> findByTrainerId(Long trainerId) {
        return trainingRepository.findByTrainerId(trainerId);
    }

    public Training addTrainerToTraining(Long trainingId, Long trainerId) {
        Training training = findById(trainingId);
        Trainer trainer = trainerService.findTrainerById(trainerId);
        training.addTrainer(trainer);
        return trainingRepository.save(training);
    }

    public void deleteById(Long trainingId) {
        if (!trainingRepository.existsById(trainingId)) {
            throw new ResourceNotFoundException("Training", trainingId);
        }
        trainingRepository.deleteById(trainingId);
    }
}
