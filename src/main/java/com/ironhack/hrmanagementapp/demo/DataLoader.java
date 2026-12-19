package com.ironhack.hrmanagementapp.demo;

import com.ironhack.hrmanagementapp.enums.*;
import com.ironhack.hrmanagementapp.model.*;
import com.ironhack.hrmanagementapp.repository.*;
import com.ironhack.hrmanagementapp.service.RoleService;
import com.ironhack.hrmanagementapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


// Inserts demo data on startup. Turned off with app.demo-data.enabled=false
// (the tests do this so each test controls its own data).
@Component
@ConditionalOnProperty(name = "app.demo-data.enabled", havingValue = "true")
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserService userService;
    private final RoleService roleService;
    private final EmployeeRepository employeeRepository;
    private final SkillRepository skillRepository;
    private final TrainerRepository trainerRepository;
    private final TrainingRepository trainingRepository;
    private final OnlineTrainingRepository onlineTrainingRepository;
    private final EnrollmentRepository enrollmentRepository;

    @Override
    public void run(String... args) throws Exception {
        roleService.save(new Role("ROLE_USER"));
        roleService.save(new Role("ROLE_ADMIN"));

        userService.saveUser(new User("Jay Jay", "jay", "1234"));
        userService.saveUser(new User("Smith Brown", "smith", "1234"));
        userService.saveUser(new User("Dove Berry", "dove", "1234"));
        userService.saveUser(new User("Christian Muller", "christian", "1234"));

        roleService.addRoleToUser("jay", "ROLE_USER");
        roleService.addRoleToUser("smith", "ROLE_ADMIN");
        roleService.addRoleToUser("dove", "ROLE_USER");
        roleService.addRoleToUser("christian", "ROLE_ADMIN");
        roleService.addRoleToUser("christian", "ROLE_USER");



        //Skills

        Skill customer_handling_skill = new Skill("customer_handling_skill",
                "Handling all Customers questions and complaints through calls and emails");
        skillRepository.save(customer_handling_skill);

        Skill time_management =  new Skill("time_management",
                "Managing Time to save resources and increase productivity");
        skillRepository.save(time_management);

        Skill technical_literacy = new Skill("technical_literacy",
                "The understanding and practical use of modern tools and technologies");
        skillRepository.save(technical_literacy);

        Skill leadership = new Skill("leadership",
                "Inspiring and guiding others to achieve collective objectives");
        skillRepository.save(leadership);

        Skill teamwork = new Skill("teamwork",
                "Working effectively with others toward a shared goal");
        skillRepository.save(teamwork);

        Skill problem_solving = new Skill("problem_solving",
                "The capacity to analyze challenges and find effective, creative solutions");
        skillRepository.save(problem_solving);

        Skill communication =  new Skill("communication",
                "The ability to clearly express ideas both verbally and in writing");
        skillRepository.save(communication);

        Skill research_expert = new Skill("research_expert",
                "Research and Methodology for increased information dissemination");
        skillRepository.save(research_expert);


        //Employee
        Employee anikybee = new Employee("anikybee", "anikybee@example.com",
                LocalDate.of(2008, 2, 26), "Manager", "Yard",
                2, Boolean.FALSE, EmployeeStatus.ACTIVE);

        //Add Skills
        anikybee.addSkill(leadership);
        anikybee.addSkill(teamwork);
        employeeRepository.save(anikybee);


        Employee omolara = new Employee("omolara", "omolara@example.com",
                LocalDate.of(2002, 6, 20), "Personal Assistance", "Fulfillment Center",
                10, Boolean.TRUE, EmployeeStatus.ACTIVE);

        omolara.addSkill(customer_handling_skill);
        omolara.addSkill(time_management);
        employeeRepository.save(omolara);


        Employee ademola = new Employee("ademola", "ademola@example.com",
                LocalDate.of(2010, 5, 26),"Operations", "Key Account Manager",
                5, Boolean.TRUE, EmployeeStatus.ACTIVE);

        ademola.addSkill(technical_literacy);
        ademola.addSkill(teamwork);
        employeeRepository.save(ademola);


        Employee obafemi = new Employee("obafemi", "obafemi@examplw.com",
                LocalDate.of(2007, 5, 30),  "Procurement", "Facility",
                6, Boolean.TRUE, EmployeeStatus.INACTIVE);
        obafemi.addSkill(technical_literacy);
        obafemi.addSkill(problem_solving);
        employeeRepository.save(obafemi);


        Employee ayomide = new Employee("ayomide", "ayomide@example.com",
                LocalDate.of(2002, 4, 24), "Operations", "Ops Assistance",
                15, Boolean.FALSE, EmployeeStatus.INACTIVE);

        ayomide.addSkill(technical_literacy);
        ayomide.addSkill(time_management);
        employeeRepository.save(ayomide);

        Employee tolulope = new Employee("tolulope", "tolulope@example.com",
                LocalDate.of(2009, 3, 4), "IT Expert", "IT Dept.",5,
                Boolean.TRUE, EmployeeStatus.ACTIVE);

        tolulope.addSkill(customer_handling_skill);
        tolulope.addSkill(time_management);
        employeeRepository.save(tolulope);

        var tolani = new Employee("tolani", "tolani@example.com",
                LocalDate.of(2013, 5, 14), "Solutions", "Problem Solve",  7,
                Boolean.TRUE, EmployeeStatus.ACTIVE);

        tolani.addSkill(technical_literacy);
        tolani.addSkill(time_management);
        employeeRepository.save(tolani);


        var olamilekan = new Employee("olamilekan", "olamilekan@example.com",
                LocalDate.of(2021, 8, 27), "Safety", "Safety Officer", 5,
                Boolean.TRUE, EmployeeStatus.ACTIVE);

        olamilekan.addSkill(communication);
        olamilekan.addSkill(research_expert);
        employeeRepository.save(olamilekan);



        //Training
        var time_management_training = new Training("time_management_training", "Managing time",
                LocalDate.of(2025, 4, 20),
                LocalDate.of(2025, 10, 20), TrainingStatus.COMPLETED, 24,
                "Board Room", TrainingMode.PHYSICAL);
        trainingRepository.save(time_management_training);

        var problem_solve_training = new Training("problem_solve_training", "Solving Work-Related Problems",
                LocalDate.of(2024, 5, 11),
                LocalDate.of(2024, 10, 11),
                TrainingStatus.COMPLETED, 20, "Training Room", TrainingMode.ONLINE);
        trainingRepository.save(problem_solve_training);

        var computer_literacy_training = new Training("computer_literacy_training", "Researching and getting meaningful information useful for growth",
                LocalDate.of(2022, 2, 28),
                LocalDate.of(2022, 5, 28),
                TrainingStatus.COMPLETED, 12, "Training Room", TrainingMode.PHYSICAL);
        trainingRepository.save(computer_literacy_training);

        //Online Training
        var english_language_course = new OnlineTraining("english_language_course", "Read and Write English",
                TrainingStatus.NOT_STARTED, 4, TrainingMode.ONLINE, "Video", "One-to-One");
        onlineTrainingRepository.save(english_language_course);

        var french_language_course = new OnlineTraining("french_language_course", "Read and Write French",
                TrainingStatus.IN_PROGRESS, 8, TrainingMode.PHYSICAL, "PDF File", "Self_learning" );
        onlineTrainingRepository.save(french_language_course);

        //Trainers
        var joel = new Trainer("joel", TrainerAvailability.AVAILABLE);
        trainerRepository.save(joel);

        var micheal = new Trainer("micheal", TrainerAvailability.AVAILABLE);
        trainerRepository.save(micheal);

        var bookoons =  new Trainer("bookoons", TrainerAvailability.UNAVAILABLE);
        trainerRepository.save(bookoons);

        var funmilayo = new Trainer("funmilayo", TrainerAvailability.AVAILABLE);
        trainerRepository.save(funmilayo);

        var rose =  new Trainer("rose", TrainerAvailability.AVAILABLE);
        trainerRepository.save(rose);

        var dove =   new Trainer("dove", TrainerAvailability.AVAILABLE);
        trainerRepository.save(dove);

        //Add Trainer to training
        time_management_training.addTrainer(joel);
        trainingRepository.save(time_management_training);

        problem_solve_training.addTrainer(funmilayo);
        trainingRepository.save(problem_solve_training);

        computer_literacy_training.addTrainer(rose);
        trainingRepository.save(computer_literacy_training);

        //Add training to Employee
        var tmt = anikybee.addTraining(time_management_training);
        employeeRepository.save(tmt);

        var pst = tolani.addTraining(problem_solve_training);
        employeeRepository.save(pst);

        var clt = olamilekan.addTraining(computer_literacy_training);
        employeeRepository.save(clt);

        var elc = omolara.addTraining(english_language_course);
        employeeRepository.save(elc);

        var flc = obafemi.addTraining(french_language_course);
        employeeRepository.save(flc);



        //Enrol Employee
        Enrollment enrol1 = new Enrollment();
        enrol1.setEmployee(anikybee);
        enrol1.setTraining(time_management_training);
        enrol1.setEnrollmentDate(LocalDate.now());
        enrol1.setEnrollmentStatus(EnrollmentStatus.ENROLLED);
        enrollmentRepository.save(enrol1);

        Enrollment enrol2 = new Enrollment();
        enrol2.setEmployee(olamilekan);
        enrol2.setTraining(problem_solve_training);
        enrol2.setEnrollmentDate(LocalDate.of(2024, 4, 15));
        enrol2.setEnrollmentStatus(EnrollmentStatus.CANCELLED);
        enrollmentRepository.save(enrol2);

        Enrollment enrol3 = new Enrollment();
        enrol3.setEmployee(obafemi);
        enrol3.setTraining(time_management_training);
        enrol3.setEnrollmentDate(LocalDate.of(2025, 5, 23));
        enrol3.setEnrollmentStatus(EnrollmentStatus.ENROLLED);
        enrollmentRepository.save(enrol3);

        Enrollment enrol4 = new Enrollment();
        enrol4.setEmployee(ademola);
        enrol4.setTraining(computer_literacy_training);
        enrol4.setEnrollmentDate(LocalDate.now());
        enrol4.setEnrollmentStatus(EnrollmentStatus.ENROLLED);
        enrollmentRepository.save(enrol4);


    }
}
