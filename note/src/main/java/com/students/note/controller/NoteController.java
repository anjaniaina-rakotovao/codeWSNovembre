package com.students.note.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.students.note.service.NoteService;
import com.students.note.response.*;
import com.students.note.dto.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @GetMapping("/semester/{semesterId}/year/{schoolYearId}")
    public ResponseEntity<ApiResponse<List<NoteDto>>> getNotesBySemester(
            @PathVariable int semesterId,
            @PathVariable int schoolYearId) {
        try {
            List<NoteDto> notes = noteService.getNotesBySemester(semesterId, schoolYearId);
            return ResponseEntity.ok(new ApiResponse<>(ApiResponse.Status.SUCCESS, notes, null));
        } catch (Exception e) {
            ApiError error = new ApiError("500", "Erreur serveur", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(ApiResponse.Status.ERROR, null, error));
        }
    }

    @GetMapping("/year/{schoolYearId}")
    public ResponseEntity<ApiResponse<List<NoteDto>>> getNotesByYear(
            @PathVariable int schoolYearId) {
        try {
            List<NoteDto> notes = noteService.getNotesByYear(schoolYearId);
            return ResponseEntity.ok(new ApiResponse<>(ApiResponse.Status.SUCCESS, notes, null));
        } catch (Exception e) {
            ApiError error = new ApiError("500", "Erreur serveur", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(ApiResponse.Status.ERROR, null, error));
        }
    }
}

