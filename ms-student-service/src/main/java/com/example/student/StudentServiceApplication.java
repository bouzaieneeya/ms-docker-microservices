package com.example.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentServiceApplication.class, args);
    }

    // Données de démonstration (chaque instance a sa propre base H2 en mémoire)
    @Bean
    CommandLineRunner initData(StudentRepository repo) {
        return args -> {
            repo.save(new Student(null, "Amine", "Ben Salah", "amine@example.com"));
            repo.save(new Student(null, "Sarra", "Trabelsi", "sarra@example.com"));
            repo.save(new Student(null, "Yassine", "Mejri", "yassine@example.com"));
        };
    }
}
