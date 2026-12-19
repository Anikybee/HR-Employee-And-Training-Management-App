package com.ironhack.hrmanagementapp.controller;

import com.ironhack.hrmanagementapp.model.Skill;
import com.ironhack.hrmanagementapp.service.SkillService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/skills")
public class SkillController {

    private final SkillService skillService;
    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @GetMapping
    public List<Skill> findAllSkills() {
        return skillService.findAllSkills();
    }

    @GetMapping ("/id/{id}")
    public Skill getSkillById(@PathVariable Long id){
        return skillService.findById(id);
    }

    @GetMapping("/name/{name}")
    public List<Skill> findByName(@PathVariable String name){
        return skillService.findByName(name);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Skill create(@RequestBody Skill skill) {
        return skillService.save(skill);
    }

    @PutMapping("/{id}")
    public Skill updateSkill(@PathVariable Long id, @RequestBody Skill skill) {
        return skillService.update(id, skill);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus (HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id){
        skillService.deleteById(id);
    }









}
