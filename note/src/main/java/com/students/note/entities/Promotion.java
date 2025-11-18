package com.students.note.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "promotion")
public class Promotion {

    @Id
    @Column(name = "id_promotion", length = 50)
    private String idPromotion;

    @Column(length = 50, unique = true)
    private String libelle;

    @Column(name = "annee_debut", nullable = false)
    private int anneeDebut;

    public Promotion(String idPromotion, String libelle, int anneeDebut) {
        this.idPromotion = idPromotion;
        this.libelle = libelle;
        this.anneeDebut = anneeDebut;
    }

    public Promotion() {
    }

    public String getIdPromotion() {
        return idPromotion;
    }

    public void setIdPromotion(String idPromotion) {
        this.idPromotion = idPromotion;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getAnneeDebut() {
        return anneeDebut;
    }

    public void setAnneeDebut(int anneeDebut) {
        this.anneeDebut = anneeDebut;
    }

    
}

