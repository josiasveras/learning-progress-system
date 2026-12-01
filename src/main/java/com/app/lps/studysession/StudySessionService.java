package com.app.lps.studysession;

import com.app.lps.goal.GoalService;
import com.app.lps.goal.TaskSummaryResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudySessionService {

    private final StudySessionRepository studySessionRepository;
    private final GoalService goalService;

    public StudySessionService(StudySessionRepository studySessionRepository, GoalService goalService) {
        this.studySessionRepository = studySessionRepository;
        this.goalService = goalService;
    }

    private StudySessionResponse toStudySessionResponse(StudySession studySession) {
        TaskSummaryResponse taskSummaryResponse = goalService.toTaskSummaryResponse(studySession.getTask());

        return new StudySessionResponse(
                studySession.getId(),
                taskSummaryResponse,
                studySession.getDate(),
                studySession.getDurationMinutes(),
                studySession.getComprehension(),
                studySession.getDifficulty(),
                studySession.getNote(),
                studySession.getCreatedAt()
        );
    }

    public StudySessionResponse getStudySessionById(Long id) {
        StudySession studySession = studySessionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Study Session with ID " + id + " not found."));

        return toStudySessionResponse(studySession);
    }

    public List<StudySessionResponse> getStudySessions() {
        List<StudySession> studySessions = studySessionRepository.findAll();

        return studySessions.stream()
                .map(this::toStudySessionResponse)
                .toList();
    }
}
