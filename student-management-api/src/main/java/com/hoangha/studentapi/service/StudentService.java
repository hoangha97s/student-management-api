package com.hoangha.studentapi.service;

import com.hoangha.studentapi.model.Student;
import com.hoangha.studentapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student createStudent(Student student) {
        student.setId(null); // đảm bảo id luôn được sinh mới
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        updatedStudent.setId(id);
        return studentRepository.save(updatedStudent);
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.deleteById(id)) {
            throw new StudentNotFoundException(id);
        }
    }
}
