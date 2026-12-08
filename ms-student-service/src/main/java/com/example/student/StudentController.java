package com.example.student;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class StudentController {

    private final StudentRepository repository;

    @Value("${server.port}")
    private String port;

    @Value("${spring.application.name}")
    private String appName;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/student")
    public List<Student> findAll() {
        return repository.findAll();
    }

    @GetMapping(value = "/student/{student-id}", produces = "application/json")
    public Student findById(@PathVariable("student-id") Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Étudiant introuvable : " + id));
    }

    @PostMapping("/student")
    public Student create(@RequestBody Student student) {
        student.setId(null);
        return repository.save(student);
    }

    // Permet d'observer le load balancing : indique quelle instance a répondu
    @GetMapping("/api/instance")
    public Map<String, String> instance() {
        return Map.of("service", appName, "port", port);
    }
}
