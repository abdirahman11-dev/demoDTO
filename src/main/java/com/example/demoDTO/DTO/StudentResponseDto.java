package com.example.demoDTO.DTO;

import com.example.demoDTO.Student.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentResponseDto {
    private Long id;
    private String name;
    private String email;

    public StudentResponseDto(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //convert from entity to dto
    public static StudentResponseDto fromEntity(Student student){
        return new StudentResponseDto(
                student.getId(),
                student.getName(),
                student.getEmail()
        );


    }

    public static List<StudentResponseDto> fromAll(List<Student> students){
        List<StudentResponseDto> response = new ArrayList<>();
        for(Student student : students){
            response.add(StudentResponseDto.fromEntity(student));
        }
        return response;
    }
}
