package com.agietsoft.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class StudentConfig {
    // access repository
    @Bean
    CommandLineRunner commandLineRunner(
            StudentRepository repository) {
        return args -> {
            Student allen = new Student(

                    "Allen",
                    "allen@gmail.com",
                    LocalDate.of(2020, Month.DECEMBER, 10)

            );

            Student mary = new Student(

                    "Mary",
                    "mary@gmail.com",
                    LocalDate.of(2022, Month.DECEMBER, 1)

            );
            repository.saveAll(
                    List.of(allen, mary)
            );
        };
    }
}
