package com.students.note.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "subject")
public class Subject {

    @Id
    @Column(name = "id_subject", length = 50)
    private String idSubject;

    @Column(length = 50)
    private String libelle;

    private Integer coeff;
    private Integer credit;

    @ManyToOne
    @JoinColumn(name = "id_semester", nullable = false)
    private Semester semester;

    @ManyToOne
    @JoinColumn(name = "id_courses", nullable = false)
    private Courses courses;

    public Subject(String idSubject, String libelle, Integer coeff, Integer credit, Semester semester,
            Courses courses) {
        this.idSubject = idSubject;
        this.libelle = libelle;
        this.coeff = coeff;
        this.credit = credit;
        this.semester = semester;
        this.courses = courses;
    }

    public Subject() {
    }

    public String getIdSubject() {
        return idSubject;
    }

    public void setIdSubject(String idSubject) {
        this.idSubject = idSubject;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getCoeff() {
        return coeff;
    }

    public void setCoeff(Integer coeff) {
        this.coeff = coeff;
    }

    public Integer getCredit() {
        return credit;
    }

    public void setCredit(Integer credit) {
        this.credit = credit;
    }

    public Semester getSemester() {
        return semester;
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
    }

    public Courses getCourses() {
        return courses;
    }

    public void setCourses(Courses courses) {
        this.courses = courses;
    }

}
