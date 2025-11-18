package com.example.note.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mentionType")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MentionType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMentionType;

    @Column(nullable = false, length = 50)
    private String valueLabel; // ex: "Passable", "Assez bien", ...
}
