package com.students.note.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.students.note.entities.NoteSession;
import com.students.note.entities.NoteSessionId;

import java.util.List;

public interface NoteSessionRepository extends JpaRepository<NoteSession, NoteSessionId> {

    @Query("SELECT n FROM NoteSession n " +
           "WHERE n.session.subject.semester.idSemester = :semesterId " +
           "AND n.schoolYear.idSchoolYear = :schoolYearId")
    List<NoteSession> findBySemesterAndSchoolYear(@Param("semesterId") int semesterId,
                                                  @Param("schoolYearId") int schoolYearId);

    @Query("SELECT n FROM NoteSession n " +
           "WHERE n.schoolYear.idSchoolYear = :schoolYearId")
    List<NoteSession> findBySchoolYear(@Param("schoolYearId") int schoolYearId);
}
