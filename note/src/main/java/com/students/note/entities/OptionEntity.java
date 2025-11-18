package com.students.note.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "options")
public class OptionEntity {

    @Id
    @Column(name = "id_option", length = 50)
    private String idOption;

    @Column(length = 50)
    private String libelle;

    public OptionEntity(String idOption, String libelle) {
        this.idOption = idOption;
        this.libelle = libelle;
    }

    public OptionEntity() {
    }

    public String getIdOption() {
        return idOption;
    }

    public void setIdOption(String idOption) {
        this.idOption = idOption;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    
}
