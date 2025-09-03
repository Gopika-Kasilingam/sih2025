package com.example.sih.repository;

import com.example.sih.entity.StudentDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<StudentDocument, Long> {
    Optional<StudentDocument> findByRollNo(String rollNo);
}
