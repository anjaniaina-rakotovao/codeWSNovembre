package com.students.note.entities;

import java.io.Serializable;

import jakarta.persistence.Embeddable;


@Embeddable
public class NoteSessionId implements Serializable {

    private String idStudent;
    private Integer idSession;
    private Integer idSchoolYear;

    public NoteSessionId(String idStudent, Integer idSession, Integer idSchoolYear) {
        this.idStudent = idStudent;
        this.idSession = idSession;
        this.idSchoolYear = idSchoolYear;
    }

    public NoteSessionId() {
    }

    public String getIdStudent() {
        return idStudent;
    }

    public void setIdStudent(String idStudent) {
        this.idStudent = idStudent;
    }

    public Integer getIdSession() {
        return idSession;
    }

    public void setIdSession(Integer idSession) {
        this.idSession = idSession;
    }

    public Integer getIdSchoolYear() {
        return idSchoolYear;
    }

    public void setIdSchoolYear(Integer idSchoolYear) {
        this.idSchoolYear = idSchoolYear;
    }

}
