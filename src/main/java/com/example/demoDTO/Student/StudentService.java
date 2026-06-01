package com.example.demoDTO.Student;

import com.example.demoDTO.DTO.CreateRequestDto;
import com.example.demoDTO.DTO.StudentResponseDto;
import com.example.demoDTO.DTO.UpdateRequestDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();

    private AtomicLong idGenerator = new AtomicLong();
    //GET BY ID
    public StudentResponseDto getById(Long id){
        return StudentResponseDto.fromEntity( students.get(Math.toIntExact(id)));
    }

    //GET ALL
    public List<StudentResponseDto> getAllStudents(){
        return StudentResponseDto.fromAll(students);
    }

    //CREATE
    public StudentResponseDto createStudent(CreateRequestDto student){
        Long stdId =idGenerator.incrementAndGet();
        //convert dto request to entity
        Student newStudent = new Student(
                stdId,
                student.getName(),
                student.getEmail(),
                student.getPassword(),
                student.isActive()
        );
        students.add(newStudent);
        return StudentResponseDto.fromEntity(newStudent);
    }

    //delete
    public void deleteStudent(Long id){
         students.remove(id);

    }

    //Update

    public StudentResponseDto updateStudent (Long id, UpdateRequestDto student){
        Student updatedStudent = new Student(
                student.getName(),
                student.getEmail()
        );
        students.add(Math.toIntExact(id), updatedStudent);
        return StudentResponseDto.fromEntity(updatedStudent);
    }


}
