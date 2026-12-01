package com.app.lps.studysession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/lps/api")
public class StudySessionController {

    private final StudySessionService studySessionService;

    public StudySessionController(StudySessionService studySessionService) {
        this.studySessionService = studySessionService;
    }

    @GetMapping("/v1/study-sessions/{id}")
    public ResponseEntity<StudySessionResponse> getStudySessionById(@PathVariable Long id) {
        StudySessionResponse studySessionResponse = studySessionService.getStudySessionById(id);
        return ResponseEntity.status(HttpStatus.OK).body(studySessionResponse);
    }

    @GetMapping("/v1/study-sessions")
    public ResponseEntity<List<StudySessionResponse>> getStudySessions() {
        List<StudySessionResponse> studySessionResponses = studySessionService.getStudySessions();
        return ResponseEntity.status(HttpStatus.OK).body(studySessionResponses);
    }
}
