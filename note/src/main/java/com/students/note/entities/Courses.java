package com.students.note.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Courses {

    @Id
    @Column(name = "id_courses")
    private Integer idCourses;

    @Column(length = 50, nullable = false)
    private String libelle;

    public Courses(Integer idCourses, String libelle) {
        this.idCourses = idCourses;
        this.libelle = libelle;
    }

    public Courses() {
    }

    public Integer getIdCourses() {
        return idCourses;
    }

    public void setIdCourses(Integer idCourses) {
        this.idCourses = idCourses;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

}
