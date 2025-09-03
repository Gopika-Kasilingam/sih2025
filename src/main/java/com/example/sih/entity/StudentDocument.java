package com.example.sih.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "student_documents")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;              // Student Name
    private String rollNo;            // Student Roll Number
    private String institutionCode;   // Institution Code
    private int yearOfGraduation;     // Year of Graduation

    private String documentName;      // File name
    private String documentType;      // MIME type (pdf/png/jpeg)

    @Lob
    @Column(name = "document_data", columnDefinition = "LONGBLOB")
    private byte[] documentData;
}
