package com.nirbhay.studentcourse.service;

import com.nirbhay.studentcourse.entity.Student;
import com.nirbhay.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentServiceTest {

    @Mock
    private StudentRepository repo;

    @InjectMocks
    private StudentService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void testGetAllStudents() {
        when(repo.findAll()).thenReturn(List.of(new Student()));

        List<Student> students = service.getAllStudents();

        assertEquals(1, students.size());
    }


    @Test
    void testSaveStudent() {
        Student student = new Student();
        student.setName("Test");

        when(repo.save(student)).thenReturn(student);

        Student saved = service.save(student);

        assertEquals("Test", saved.getName());
    }


    @Test
    void testUpdateStudent() {
        Student existing = new Student();
        existing.setId(1L);
        existing.setName("Old");

        Student updated = new Student();
        updated.setName("New");

        when(repo.findById(1L)).thenReturn(Optional.of(existing));
        when(repo.save(any(Student.class))).thenReturn(existing);

        Student result = service.update(1L, updated);

        assertEquals("New", result.getName());
    }
}