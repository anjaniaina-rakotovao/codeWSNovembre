package com.students.note.entities;
import java.io.Serializable;

import jakarta.persistence.Embeddable;

@Embeddable
public class StatusOptionSubjectId implements Serializable {

    private String idSubject;
    private String idOption;

    public StatusOptionSubjectId(String idSubject, String idOption) {
        this.idSubject = idSubject;
        this.idOption = idOption;
    }

    public StatusOptionSubjectId() {
    }

    public String getIdSubject() {
        return idSubject;
    }

    public void setIdSubject(String idSubject) {
        this.idSubject = idSubject;
    }

    public String getIdOption() {
        return idOption;
    }

    public void setIdOption(String idOption) {
        this.idOption = idOption;
    }

}
