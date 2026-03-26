package com.antonio.hello_spring.validator;

import com.antonio.hello_spring.exception.BadRequestException;
import com.antonio.hello_spring.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentValidator {
    // validation for student reference
    public void validateStudent (Student student) {
        if (student.getReference() == null || student.getReference().isBlank()) {
            throw new BadRequestException("NewStudent.reference cannot be null");
        }
    }

    // validation for request header
    public void validateHeader (String acceptHeader) {
        if(acceptHeader == null || acceptHeader.isBlank()) {
            throw new BadRequestException("Header 'Accept' cannot be null or void");
        }
    }
}
