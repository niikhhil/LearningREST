package com.nicks.dev.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nicks.dev.DTO.StudentDTO;


@RestController
public class StudentController {

    @GetMapping("/student")
    public StudentDTO getStudent() {
        return new StudentDTO(220L, "Nicks Codes", "nikhliyadav9305@gmail.com");
    }

    @GetMapping("/student/{id}")
    public StudentDTO getStudentById() {
        return new StudentDTO(220L, "Nicks Codes", "nikhliyadav9305@gmail.com");
    }
}
