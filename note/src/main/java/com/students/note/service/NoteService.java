package com.students.note.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.students.note.repository.*;
import com.students.note.dto.*;
import com.students.note.entities.*;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class NoteService {

    @Autowired
    private NoteSessionRepository noteSessionRepository;

    public List<NoteDto> getNotesBySemester(int semesterId, int schoolYearId) {
        List<NoteSession> notes = noteSessionRepository.findBySemesterAndSchoolYear(semesterId, schoolYearId);

        return notes.stream().map(n -> {
            NoteDto dto = new NoteDto();
            dto.setIdStudent(n.getStudent().getIdStudent());
            dto.setStudentName(n.getStudent().getNom());
            dto.setStudentFirstName(n.getStudent().getPrenom());
            dto.setSubject(n.getSession().getSubject().getLibelle());
            dto.setNote(n.getNote());
            dto.setResult(n.getResult());
            dto.setSemester(n.getSession().getSubject().getSemester().getLibelle());
            dto.setSchoolYear(n.getSchoolYear().getYearDebut());
            return dto;
        }).collect(Collectors.toList());
    }

    public List<NoteDto> getNotesByYear(int schoolYearId) {
        List<NoteSession> notes = noteSessionRepository.findBySchoolYear(schoolYearId);

        return notes.stream().map(n -> {
            NoteDto dto = new NoteDto();
            dto.setIdStudent(n.getStudent().getIdStudent());
            dto.setStudentName(n.getStudent().getNom());
            dto.setStudentFirstName(n.getStudent().getPrenom());
            dto.setSubject(n.getSession().getSubject().getLibelle());
            dto.setNote(n.getNote());
            dto.setResult(n.getResult());
            dto.setSemester(n.getSession().getSubject().getSemester().getLibelle());
            dto.setSchoolYear(n.getSchoolYear().getYearDebut());
            return dto;
        }).collect(Collectors.toList());
    }
}
