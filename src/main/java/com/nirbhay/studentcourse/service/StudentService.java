package com.nirbhay.studentcourse.service;

import com.nirbhay.studentcourse.repository.StudentRepository;
import com.nirbhay.studentcourse.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;


    public List<Student> getAllStudents() {
        return repo.findAll();
    }


    public List<Student> getStudentsWithCourses() {
        return repo.findStudentsWithCourses();
    }


    public Student save(Student s) {
        return repo.save(s);
    }


    public Student update(Long id, Student s) {
        Student existing = repo.findById(id).orElseThrow();
        existing.setName(s.getName());
        existing.setEmail(s.getEmail());
        return repo.save(existing);
    }


    public Student getById(Long id) {
        return repo.findById(id).orElseThrow();
    }
}