package com.ironhack.hrmanagementapp.repository;

import com.ironhack.hrmanagementapp.model.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {

    List<Trainer> findByName(String name);
}
