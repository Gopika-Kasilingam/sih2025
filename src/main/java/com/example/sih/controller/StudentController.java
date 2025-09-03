package com.example.sih.controller;

import com.example.sih.entity.StudentDocument;
import com.example.sih.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService service;

    // Upload Student + Document
    @PostMapping("/upload")
    public ResponseEntity<?> uploadStudentDocument(
            @RequestParam("name") String name,
            @RequestParam("rollNo") String rollNo,
            @RequestParam("institutionCode") String institutionCode,
            @RequestParam("yearOfGraduation") int yearOfGraduation,
            @RequestParam("file") MultipartFile file) throws IOException {

        String response = service.uploadStudentDocument(name, rollNo, institutionCode, yearOfGraduation, file);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // Download document using rollNo
    @GetMapping("/download/{rollNo}")
    public ResponseEntity<?> downloadDocument(@PathVariable String rollNo) {
        StudentDocument studentDoc = service.downloadDocument(rollNo);
        if (studentDoc == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Document not found for Roll No: " + rollNo);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.valueOf(studentDoc.getDocumentType()))
                .header("Content-Disposition", "attachment; filename=\"" + studentDoc.getDocumentName() + "\"")
                .body(studentDoc.getDocumentData());
    }
}
