package com.example.note.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "course")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCourse;

    @Column(nullable = false, length = 50, unique = true)
    private String courseCode;

    @Column(nullable = false, length = 100)
    private String label;

    @Column(nullable = false)
    private Integer credit;
}
