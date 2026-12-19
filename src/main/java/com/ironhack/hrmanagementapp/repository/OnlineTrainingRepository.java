package com.ironhack.hrmanagementapp.repository;

import com.ironhack.hrmanagementapp.model.OnlineTraining;
import org.springframework.data.jpa.repository.JpaRepository;

// The ID type must match the entity's @Id field (Long, inherited from Training)
public interface OnlineTrainingRepository extends JpaRepository<OnlineTraining, Long> {
}
