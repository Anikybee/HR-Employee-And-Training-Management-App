package com.ironhack.hrmanagementapp.service;


import com.ironhack.hrmanagementapp.model.Training;
import com.ironhack.hrmanagementapp.repository.TrainerRepository;
import com.ironhack.hrmanagementapp.repository.TrainingRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingService {

    private final TrainingRepository trainingRepository;
    private final TrainerService trainerService;
    private final TrainerRepository trainerRepository;

    private TrainingService (TrainingRepository trainingRepository, TrainerService trainerService, TrainerRepository trainerRepository) {
        this.trainingRepository = trainingRepository;
        this.trainerService = trainerService;
        this.trainerRepository = trainerRepository;
    }

    public List<Training> findAllTrainings(){
        return trainingRepository.findAll();
    }

    public Training save(Training training){
        return trainingRepository.save(training);
    }

    public Training createTraining(Training training){
        return trainingRepository.save(training);
    }

    public Training updateTrainingById(Training training){
        return trainingRepository.save(training);
    }


    //find training by training id
    public Training findById(Long trainingId){
        return trainingRepository.findById(trainingId).orElseThrow(() -> new RuntimeException("Training not found with id: " + trainingId));
    }


    //find training by training name
    public List<Training> findByName(String name) {
        List<Training> trainings = trainingRepository.findByName(name);
        if (trainings.isEmpty()) {
            throw new RuntimeException("No training found with name: " + name);
        }
        return trainings;
    }

    // find training by trainer id
    public List<Training> findByTrainerId(Long trainerId){
        List<Training> trainings = trainingRepository.findByTrainerId(trainerId);
        if(trainings.isEmpty()){
            throw new EntityNotFoundException("Trainer with id " + trainerId + " not found");
        }
        return trainings;
    }


    // add trainer to training
    public Training addTrainerToTraining(Long trainingId, Long trainerId){
        var training = trainingRepository.findById(trainingId).orElseThrow(() -> new RuntimeException("Training not found with id:" + trainingId));
        var trainer = trainerService.findTrainerById(trainerId);

        training.addTrainer(trainer);
        return trainingRepository.save(training);
    }


    public void deleteById(Long id){
        trainingRepository.deleteById(id);
    }

//    public void deleteTrainerFromTraining(Long trainerId, Long trainingId){
//        trainingRepository.deleteById(trainerId);
//    }
}
