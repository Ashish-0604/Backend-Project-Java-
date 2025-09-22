package com.example.kpritcurd.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.kpritcurd.entity.Student;

public interface StudentRepo extends JpaRepository<Student,Integer>{

}
