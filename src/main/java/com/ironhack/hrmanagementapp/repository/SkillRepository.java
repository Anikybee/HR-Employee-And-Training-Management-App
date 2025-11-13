package com.ironhack.hrmanagementapp.repository;

import com.ironhack.hrmanagementapp.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findByName(String name);
}
