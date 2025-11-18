package com.students.note.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "status_option_subject")
public class StatusOptionSubject {

    @EmbeddedId
    private StatusOptionSubjectId id;

    @ManyToOne
    @MapsId("idSubject")
    @JoinColumn(name = "id_subject")
    private Subject subject;

    @ManyToOne
    @MapsId("idOption")
    @JoinColumn(name = "id_option")
    private OptionEntity option;

    private String status;

    public StatusOptionSubject(StatusOptionSubjectId id, Subject subject, OptionEntity option, String status) {
        this.id = id;
        this.subject = subject;
        this.option = option;
        this.status = status;
    }

    public StatusOptionSubject() {
    }

    public StatusOptionSubjectId getId() {
        return id;
    }

    public void setId(StatusOptionSubjectId id) {
        this.id = id;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public OptionEntity getOption() {
        return option;
    }

    public void setOption(OptionEntity option) {
        this.option = option;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
}
