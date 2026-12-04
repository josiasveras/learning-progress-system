package com.app.lps.studysession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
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

    @PostMapping("/v1/study-sessions")
    public ResponseEntity<StudySessionResponse> createStudySession(@RequestBody StudySessionRequest studySessionRequest) {
        StudySessionResponse studySessionResponse = studySessionService.createStudySession(studySessionRequest);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(studySessionResponse.id())
                .toUri();
        return ResponseEntity.created(uri).body(studySessionResponse);
    }

    @PatchMapping("/v1/study-sessions/{id}")
    public ResponseEntity<StudySessionResponse> updateStudySessionPartiallyById(@PathVariable Long id, @RequestBody StudySessionRequest studySessionRequest) {
        StudySessionResponse studySessionResponse = studySessionService.updateStudySessionPartiallyById(id, studySessionRequest);
        return ResponseEntity.ok(studySessionResponse);

    }

    @DeleteMapping("/v1/study-sessions/{id}")
    public ResponseEntity<Void> deleteStudySessionById(@PathVariable Long id) {
        studySessionService.deleteStudySessionById(id);
        return ResponseEntity.noContent().build();
    }
}
