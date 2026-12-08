package com.example.reservation;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Aucune URL : Eureka + Spring Cloud LoadBalancer résolvent "ms-student-service"
@FeignClient(name = "ms-student-service")
public interface StudentClient {

    @GetMapping(value = "/student/{student-id}", produces = "application/json")
    Student getStudentById(@PathVariable("student-id") Long studentId);

    @GetMapping("/api/instance")
    Map<String, String> getInstance();
}
