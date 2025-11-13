package com.ironhack.hrmanagementapp.repository;

import com.ironhack.hrmanagementapp.model.Training;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface TrainingRepository extends JpaRepository<Training, Long> {

  List<Training> findByName(String name);
  List<Training> findByTrainerId(Long trainerId);


}

