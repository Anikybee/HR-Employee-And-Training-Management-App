package com.ironhack.hrmanagementapp.service;

import com.ironhack.hrmanagementapp.model.Skill;
import com.ironhack.hrmanagementapp.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    public List<Skill> findAllSkills(){
        return skillRepository.findAll();
    }

    public Skill save(Skill skill) {
        return skillRepository.save(skill);
    }

    public Skill create(Skill skill){
        return skillRepository.save(skill);
    }

    public Skill findById(Long skillId) {
        return skillRepository.findById(skillId).orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));
    }

    public List<Skill> findByName(String name) {
        List<Skill> skills = skillRepository.findByName(name);
        if(skills.isEmpty()){
            throw new RuntimeException("Skill not found with name: " + name);
        }
        return skills;
    }

    public void deleteById(Long skillId) {
        skillRepository.deleteById(skillId);
    }





}
