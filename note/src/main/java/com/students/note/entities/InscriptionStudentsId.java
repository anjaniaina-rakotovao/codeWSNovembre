package com.students.note.entities;

import java.io.Serializable;

import jakarta.persistence.Embeddable;


@Embeddable
public class InscriptionStudentsId implements Serializable {

    private String idStudent;
    private Integer numeroInscription;

    public InscriptionStudentsId(String idStudent, Integer numeroInscription) {
        this.idStudent = idStudent;
        this.numeroInscription = numeroInscription;
    }

    public InscriptionStudentsId() {
    }

    public String getIdStudent() {
        return idStudent;
    }

    public void setIdStudent(String idStudent) {
        this.idStudent = idStudent;
    }

    public Integer getNumeroInscription() {
        return numeroInscription;
    }

    public void setNumeroInscription(Integer numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

}
