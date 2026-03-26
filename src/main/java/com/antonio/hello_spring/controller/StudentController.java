package com.antonio.hello_spring.controller;

import java.util.List;
import java.util.stream.Collectors;

import com.antonio.hello_spring.exception.BadRequestException;
import com.antonio.hello_spring.service.StudentService;
import com.antonio.hello_spring.validator.StudentValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.antonio.hello_spring.model.Student;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentValidator studentValidator;
    private final StudentService studentService;

    public StudentController (StudentValidator studentValidator, StudentService studentService) {
        this.studentValidator = studentValidator;
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<?> createStudents(@RequestBody List<Student> newStudents) {
        try {
            newStudents.forEach(studentValidator::validateStudent);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .header("Content-Type", "application/json")
                    .body(studentService.saveStudents(newStudents));
        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .header("Content-Type", "text/plain")
                    .body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getStudents(
            @RequestHeader(value = "Accept", required = false) String acceptHeader) {
        try {
            studentValidator.validateHeader(acceptHeader);

            List<Student> students = studentService.findStudents();
            String header = acceptHeader.toLowerCase().trim();

            if (header.contains("text/plain")) {
                String result = students.stream()
                        .map(s -> s.getFirstname() + " " + s.getLastName())
                        .collect(Collectors.joining("\n"));
                return ResponseEntity.ok()
                        .header("Content-Type", "text/plain")
                        .body(result);
            }

            if (header.contains("application/json")) {
                return ResponseEntity.ok()
                        .header("Content-Type", "application/json")
                        .body(students);
            }

            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                    .body("Format non supporté : " + acceptHeader);

        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .header("Content-Type", "text/plain")
                    .body(e.getMessage());
        }
    }
}
