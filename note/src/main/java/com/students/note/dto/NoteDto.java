package com.students.note.dto;

import java.math.BigDecimal;

public class NoteDto {
    private String idStudent;
    private String studentName;
    private String studentFirstName;
    private String subject;
    private BigDecimal note;
    private String result;
    private String semester;
    private int schoolYear;

    public NoteDto(String idStudent, String studentName, String studentFirstName, String subject, BigDecimal note,
            String result, String semester, int schoolYear) {
        this.idStudent = idStudent;
        this.studentName = studentName;
        this.studentFirstName = studentFirstName;
        this.subject = subject;
        this.note = note;
        this.result = result;
        this.semester = semester;
        this.schoolYear = schoolYear;
    }

    public NoteDto() {
    }

    public String getIdStudent() {
        return idStudent;
    }

    public void setIdStudent(String idStudent) {
        this.idStudent = idStudent;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentFirstName() {
        return studentFirstName;
    }

    public void setStudentFirstName(String studentFirstName) {
        this.studentFirstName = studentFirstName;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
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

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public int getSchoolYear() {
        return schoolYear;
    }

    public void setSchoolYear(int schoolYear) {
        this.schoolYear = schoolYear;
    }

}
