package com.example.test2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.test2.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{
    
}
