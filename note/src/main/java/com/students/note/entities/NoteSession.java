package com.students.note.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "note_session")
public class NoteSession {

    @EmbeddedId
    private NoteSessionId id;

    @ManyToOne
    @MapsId("idStudent")
    @JoinColumn(name = "id_student")
    private Student student;

    @ManyToOne
    @MapsId("idSession")
    @JoinColumn(name = "id_session")
    private Session session;

    @ManyToOne
    @MapsId("idSchoolYear")
    @JoinColumn(name = "id_school_year")
    private SchoolYear schoolYear;

    private BigDecimal note;

    @Column(nullable = false, length = 50)
    private String result;

    public NoteSession(NoteSessionId id, Student student, Session session, SchoolYear schoolYear, BigDecimal note,
            String result) {
        this.id = id;
        this.student = student;
        this.session = session;
        this.schoolYear = schoolYear;
        this.note = note;
        this.result = result;
    }

    public NoteSession() {
    }

    public NoteSessionId getId() {
        return id;
    }

    public void setId(NoteSessionId id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public SchoolYear getSchoolYear() {
        return schoolYear;
    }

    public void setSchoolYear(SchoolYear schoolYear) {
        this.schoolYear = schoolYear;
    }

    public BigDecimal getNote() {
        return note;
    }

    public void setNote(BigDecimal note) {
        this.note = note;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

}
