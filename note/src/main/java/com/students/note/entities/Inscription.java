package com.students.note.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "inscription")
public class Inscription {

    @Id
    @Column(name = "numero_inscription")
    private Integer numeroInscription;

    @Column(name = "date_inscription")
    private LocalDate dateInscription;

    @ManyToOne
    @JoinColumn(name = "id_courses", nullable = false)
    private Courses courses;

    public Inscription(Integer numeroInscription, LocalDate dateInscription, Courses courses) {
        this.numeroInscription = numeroInscription;
        this.dateInscription = dateInscription;
        this.courses = courses;
    }

    public Inscription() {
    }

    public Integer getNumeroInscription() {
        return numeroInscription;
    }

    public void setNumeroInscription(Integer numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    public Courses getCourses() {
        return courses;
    }

    public void setCourses(Courses courses) {
        this.courses = courses;
    }

}
