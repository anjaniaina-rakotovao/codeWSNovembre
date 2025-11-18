package com.students.note.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.students.note.entities.SchoolYear;

public interface SchoolYearRepository extends JpaRepository<SchoolYear, Integer> {
}

