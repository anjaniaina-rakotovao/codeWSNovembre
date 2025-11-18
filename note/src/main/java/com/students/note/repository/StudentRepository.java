package com.students.note.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.students.note.entities.Student;

public interface StudentRepository extends JpaRepository<Student, String>{
    
}
