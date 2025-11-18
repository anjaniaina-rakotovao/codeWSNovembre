package com.example.note.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "semester")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Semester {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSemester;

    @Column(nullable = false, length = 50)
    private String label; // ex: "S1", "S2", "S3", "S4"
}
