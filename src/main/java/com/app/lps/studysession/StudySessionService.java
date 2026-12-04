package com.app.lps.studysession;

import com.app.lps.goal.*;
import com.app.lps.task.Task;
import com.app.lps.task.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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

    @Transactional
    public StudySessionResponse updateStudySessionPartiallyById(Long id, StudySessionRequest studySessionRequest) {
        StudySession studySession = studySessionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Study Session with ID " + id + " not found."));

        if (studySessionRequest.taskId() != null) {
            Task task = taskRepository.findById(studySessionRequest.taskId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task with ID " + studySessionRequest.taskId() + " not found."));
            studySession.setTask(task);
        }
        if (studySessionRequest.date() != null) {
            studySession.setDate(studySessionRequest.date());
        }
        if (studySessionRequest.durationMinutes() != null) {
            studySession.setDurationMinutes(studySessionRequest.durationMinutes());
        }
        if (studySessionRequest.comprehension() != null) {
            studySession.setComprehension(studySessionRequest.comprehension());
        }
        if (studySessionRequest.difficulty() != null) {
            studySession.setDifficulty(studySessionRequest.difficulty());
        }
        if (studySessionRequest.note() != null) {
            studySession.setNote(studySessionRequest.note());
        }

        StudySession updatedStudySession = studySessionRepository.save(studySession);

        return toStudySessionResponse(updatedStudySession);
    }

    public void deleteStudySessionById(Long id) {
        if (!studySessionRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Study Session with ID " + id + " not found.");
        }

        studySessionRepository.deleteById(id);
    }
}
