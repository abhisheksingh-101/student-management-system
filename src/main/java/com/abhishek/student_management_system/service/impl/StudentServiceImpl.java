package com.abhishek.student_management_system.service.impl;

import com.abhishek.student_management_system.dto.StudentDto;
import com.abhishek.student_management_system.entity.Student;
import com.abhishek.student_management_system.repository.StudentRepo;
import com.abhishek.student_management_system.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepo studentRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepo.findAll();
        List<StudentDto> studentDto = students
                .stream()
                .map(student -> modelMapper.map(student,StudentDto.class)).toList();
        return studentDto;
    }

    @Override
    public void createStudent(StudentDto studentDto) {
        Student student = modelMapper.map(studentDto,Student.class);
        studentRepo.save(student);
    }

    @Override
    public StudentDto getStudentById(Long studentId) {
        Student student = studentRepo.findById(studentId).orElseThrow(()-> new RuntimeException("Student does not present with this id"));
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void updateStudent(StudentDto studentDto) {
        studentRepo.save(modelMapper.map(studentDto,Student.class));
    }

    @Override
    public void deleteStudent(Long studentId) {
        studentRepo.deleteById(studentId);
    }


}
