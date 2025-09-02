package com.example.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import static java.time.Month.*;

@Configuration
public class StudentConfig {
    @Bean
    CommandLineRunner commandLineRunner(StudentRepository repository){
        return args -> {
            Student s1=new Student(

                    "Lakshmi",
                    "lakshmi1105@gmail.com",
                    LocalDate.of(2003, AUGUST,10)


            );
            Student s2=new Student(

                    "Lakshmi priya",
                    "lakshmipriya1105@gmail.com",
                    LocalDate.of(2006, AUGUST,10)


            );
            repository.saveAll(List.of(s1,s2));

        };
    }
}
