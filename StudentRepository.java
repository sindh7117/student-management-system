package com.sindhu.campusmanagement.repository;

import com.sindhu.campusmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}