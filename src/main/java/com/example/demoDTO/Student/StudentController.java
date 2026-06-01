package com.example.demoDTO.Student;

import com.example.demoDTO.DTO.CreateRequestDto;
import com.example.demoDTO.DTO.StudentResponseDto;
import com.example.demoDTO.DTO.UpdateRequestDto;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentResponseDto> getAll(){
        return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public StudentResponseDto findById(@PathVariable Long id){
        return studentService.getById(id);
    }

    @PostMapping
    public StudentResponseDto addStudent(@RequestBody CreateRequestDto student){
        return studentService.createStudent(student);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
         studentService.deleteStudent(id);
    }
    @PutMapping("/{id}")
    public StudentResponseDto update(@PathVariable Long id ,@RequestBody UpdateRequestDto updatedStudent){
        return studentService.updateStudent(id, updatedStudent);
    }


}
