package com.students.note.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.students.note.entities.Session;

public interface SessionRepository extends JpaRepository<Session, Integer> {
}

