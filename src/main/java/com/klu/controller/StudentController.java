package com.klu.controller;

import com.klu.exception.StudentNotFoundException;
import com.klu.exception.InvalidInputException;
import com.klu.model.StudentDemo;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public StudentDemo getStudent(@PathVariable String id) {

        // check invalid input
        if (!id.matches("\\d+")) {
            throw new InvalidInputException("Student ID must be a number");
        }

        int studentId = Integer.parseInt(id);

        // dummy condition
        if (studentId != 1) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }

        return new StudentDemo(1, "Veda");
    }
}