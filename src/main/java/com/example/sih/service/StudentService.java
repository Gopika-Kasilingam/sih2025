package com.example.sih.service;

import com.example.sih.entity.StudentDocument;
import com.example.sih.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // Upload student info + document
    public String uploadStudentDocument(String name, String rollNo, String institutionCode,
                                        int yearOfGraduation, MultipartFile file) throws IOException {
        StudentDocument studentDoc = repository.save(
                StudentDocument.builder()
                        .name(name)
                        .rollNo(rollNo)
                        .institutionCode(institutionCode)
                        .yearOfGraduation(yearOfGraduation)
                        .documentName(file.getOriginalFilename())
                        .documentType(file.getContentType())
                        .documentData(file.getBytes())
                        .build()
        );
        return "Document uploaded successfully for student: " + studentDoc.getName();
    }

    // Download document by roll number
    public StudentDocument downloadDocument(String rollNo) {
        Optional<StudentDocument> dbDoc = repository.findByRollNo(rollNo);
        return dbDoc.orElse(null);
    }
}
