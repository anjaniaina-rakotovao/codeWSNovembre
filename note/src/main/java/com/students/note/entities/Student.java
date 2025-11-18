package com.students.note.entities;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @Column(name = "id_student", length = 50)
    private String idStudent;

    @Column(length = 50, nullable = false)
    private String nom;

    @Column(length = 50)
    private String prenom;

    @Column(name = "date_de_naissance", nullable = false)
    private LocalDate dateDeNaissance;

    public Student(String idStudent, String nom, String prenom, LocalDate dateDeNaissance) {
        this.idStudent = idStudent;
        this.nom = nom;
        this.prenom = prenom;
        this.dateDeNaissance = dateDeNaissance;
    }

    public Student() {
    }

    public String getIdStudent() {
        return idStudent;
    }

    public void setIdStudent(String idStudent) {
        this.idStudent = idStudent;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDateDeNaissance() {
        return dateDeNaissance;
    }

    public void setDateDeNaissance(LocalDate dateDeNaissance) {
        this.dateDeNaissance = dateDeNaissance;
    }


}
