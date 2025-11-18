package com.students.note.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "inscription_students")
public class InscriptionStudents {

    @EmbeddedId
    private InscriptionStudentsId id;

    @ManyToOne
    @MapsId("idStudent")
    @JoinColumn(name = "id_student")
    private Student student;

    @ManyToOne
    @MapsId("numeroInscription")
    @JoinColumn(name = "numero_inscription")
    private Inscription inscription;

    public InscriptionStudents(InscriptionStudentsId id, Student student, Inscription inscription) {
        this.id = id;
        this.student = student;
        this.inscription = inscription;
    }

    public InscriptionStudents() {
    }

    public InscriptionStudentsId getId() {
        return id;
    }

    public void setId(InscriptionStudentsId id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Inscription getInscription() {
        return inscription;
    }

    public void setInscription(Inscription inscription) {
        this.inscription = inscription;
    }

}
