package com.example.employeemanagement.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @GetMapping
    public List<String> getAllEmployees() {
        return List.of("Alice", "Bob", "Charlie");
    }

    @GetMapping("/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Employee " + id;
    }
}
