package com.students.note.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "school_year")
public class SchoolYear {

    @Id
    @Column(name = "id_school_year")
    private Integer idSchoolYear;

    @Column(name = "year_debut")
    private Integer yearDebut;

    @Column(name = "year_end")
    private Integer yearEnd;

    public SchoolYear(Integer idSchoolYear, Integer yearDebut, Integer yearEnd) {
        this.idSchoolYear = idSchoolYear;
        this.yearDebut = yearDebut;
        this.yearEnd = yearEnd;
    }

    public SchoolYear() {
    }

    public Integer getIdSchoolYear() {
        return idSchoolYear;
    }

    public void setIdSchoolYear(Integer idSchoolYear) {
        this.idSchoolYear = idSchoolYear;
    }

    public Integer getYearDebut() {
        return yearDebut;
    }

    public void setYearDebut(Integer yearDebut) {
        this.yearDebut = yearDebut;
    }

    public Integer getYearEnd() {
        return yearEnd;
    }

    public void setYearEnd(Integer yearEnd) {
        this.yearEnd = yearEnd;
    }

    
}

