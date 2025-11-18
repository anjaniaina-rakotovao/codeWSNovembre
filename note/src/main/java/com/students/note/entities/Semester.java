package com.students.note.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "semester")
public class Semester {

    @Id
    @Column(name = "id_semester")
    private Integer idSemester;

    @Column(length = 50, nullable = false)
    private String libelle;

    public Semester(Integer idSemester, String libelle) {
        this.idSemester = idSemester;
        this.libelle = libelle;
    }

    public Semester() {
    }

    public Integer getIdSemester() {
        return idSemester;
    }

    public void setIdSemester(Integer idSemester) {
        this.idSemester = idSemester;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    
}
