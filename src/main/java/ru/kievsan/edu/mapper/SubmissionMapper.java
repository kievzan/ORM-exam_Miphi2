package ru.kievsan.edu.mapper;

import ru.kievsan.edu.dto.SubmissionDto;
import ru.kievsan.edu.dto.SubmissionRequest;
import ru.kievsan.edu.model.Assignment;
import ru.kievsan.edu.model.Submission;
import ru.kievsan.edu.model.User;

public class SubmissionMapper {
    public static SubmissionDto toDto(Submission s) {
        SubmissionDto dto = new SubmissionDto();
        dto.setId(s.getId());
        dto.setAssignmentId(s.getAssignment() != null ? s.getAssignment().getId() : null);
        dto.setStudentId(s.getStudent() != null ? s.getStudent().getId() : null);
        dto.setSubmittedAt(s.getSubmittedAt());
        dto.setContent(s.getContent());
        dto.setScore(s.getScore());
        dto.setFeedback(s.getFeedback());
        return dto;
    }

    public static Submission fromRequest(SubmissionRequest request, Assignment assignment, User student) {
        Submission s = new Submission();
        s.setAssignment(assignment);
        s.setStudent(student);
        s.setContent(request.getContent());
        return s;
    }
}


