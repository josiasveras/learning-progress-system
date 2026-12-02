package com.app.lps.studysession;

import com.app.lps.goal.GoalService;
import com.app.lps.goal.TaskSummaryResponse;
import com.app.lps.task.Task;
import com.app.lps.task.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudySessionService {

    private final StudySessionRepository studySessionRepository;
    private final GoalService goalService;
    private final TaskRepository taskRepository;

    public StudySessionService(StudySessionRepository studySessionRepository, GoalService goalService, TaskRepository taskRepository) {
        this.studySessionRepository = studySessionRepository;
        this.goalService = goalService;
        this.taskRepository = taskRepository;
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

    public StudySessionResponse createStudySession(StudySessionRequest studySessionRequest) {
        Task task = taskRepository.findById(studySessionRequest.taskId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task with ID " + studySessionRequest.taskId() + " not found."));

        StudySession studySession = new StudySession(task, studySessionRequest.date(), studySessionRequest.durationMinutes(), studySessionRequest.comprehension(), studySessionRequest.difficulty(), studySessionRequest.note());

        StudySession savedStudySession = studySessionRepository.save(studySession);

        return toStudySessionResponse(savedStudySession);
    }
}
