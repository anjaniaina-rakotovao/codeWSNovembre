package com.example.note.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resultType")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResultType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idResultType;

    @Column(nullable = false, length = 50)
    private String label; // ex: "ADMIS", "AJOURNE"
}
