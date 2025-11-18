package com.students.note.entities;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "session")
public class Session {

    @Id
    @Column(name = "id_session")
    private Integer idSession;

    @Column(name = "date_session")   
    private LocalDate dateSession;

    @ManyToOne
    @JoinColumn(name = "id_subject")
    private Subject subject;

    public Session(Integer idSession, LocalDate dateSession, Subject subject) {
        this.idSession = idSession;
        this.dateSession = dateSession;
        this.subject = subject;
    }

    public Session() {
    }

    public Integer getIdSession() {
        return idSession;
    }

    public void setIdSession(Integer idSession) {
        this.idSession = idSession;
    }

    public LocalDate getDateSession() {
        return dateSession;
    }

    public void setDateSession(LocalDate dateSession) {
        this.dateSession = dateSession;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

}
