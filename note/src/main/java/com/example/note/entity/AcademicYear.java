package com.example.note.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "academicYear")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AcademicYear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAcademicYear;

    @Column(nullable = false, length = 50)
    private String academicYear;
}
