package com.antonio.hello_spring.service;

import com.antonio.hello_spring.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    // service to save students object
    public List<Student> saveStudents(List<Student> newStudents) {
        students.addAll(newStudents);
        return students;
    }

    // service to get all student in memory
    public List<Student> findStudents () {
        return students;
    }
}
