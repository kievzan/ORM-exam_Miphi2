package ru.kievsan.edu.mapper;

import ru.kievsan.edu.dto.QuizSubmissionDto;
import ru.kievsan.edu.dto.QuizSubmissionRequest;
import ru.kievsan.edu.model.Quiz;
import ru.kievsan.edu.model.QuizSubmission;
import ru.kievsan.edu.model.User;

public class QuizSubmissionMapper {
    public static QuizSubmissionDto toDto(QuizSubmission qs) {
        QuizSubmissionDto dto = new QuizSubmissionDto();
        dto.setId(qs.getId());
        dto.setQuizId(qs.getQuiz() != null ? qs.getQuiz().getId() : null);
        dto.setStudentId(qs.getStudent() != null ? qs.getStudent().getId() : null);
        dto.setScore(qs.getScore());
        dto.setTakenAt(qs.getTakenAt());
        return dto;
    }

    public static QuizSubmission fromRequest(QuizSubmissionRequest request, Quiz quiz, User student) {
        QuizSubmission qs = new QuizSubmission();
        qs.setQuiz(quiz);
        qs.setStudent(student);
        qs.setScore(request.getScore());
        return qs;
    }
}


