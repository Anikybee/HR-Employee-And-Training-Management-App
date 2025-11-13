package com.ironhack.hrmanagementapp.repository;

import com.ironhack.hrmanagementapp.model.OnlineTraining;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OnlineTrainingRepository extends JpaRepository<OnlineTraining, UUID> {
}
