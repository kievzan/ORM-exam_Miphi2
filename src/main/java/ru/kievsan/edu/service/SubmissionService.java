package ru.kievsan.edu.service;

import ru.kievsan.edu.model.Assignment;
import ru.kievsan.edu.model.Submission;
import ru.kievsan.edu.model.User;
import ru.kievsan.edu.repository.AssignmentRepository;
import ru.kievsan.edu.repository.SubmissionRepository;
import ru.kievsan.edu.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public SubmissionService(SubmissionRepository submissionRepository, AssignmentRepository assignmentRepository, UserRepository userRepository) {
        this.submissionRepository = submissionRepository;
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
    }

    public List<Submission> findAll() { return submissionRepository.findAll(); }

    public Submission getById(Long id) { return submissionRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Submission not found")); }

    public List<Submission> getByAssignment(Long assignmentId) {
        Assignment assignment = assignmentRepository.findById(assignmentId).orElseThrow(() -> new NoSuchElementException("Assignment not found"));
        return submissionRepository.findByAssignment(assignment);
    }

    public List<Submission> getByStudent(Long studentId) {
        User student = userRepository.findById(studentId).orElseThrow(() -> new NoSuchElementException("Student not found"));
        return submissionRepository.findByStudent(student);
    }

    public Submission create(Submission s) {
        if (submissionRepository.findByStudentAndAssignment(s.getStudent(), s.getAssignment()).isPresent()) {
            throw new IllegalStateException("Student has already submitted this assignment");
        }
        return submissionRepository.save(s);
    }

    public Submission grade(Long id, Integer score, String feedback) {
        Submission s = getById(id);
        s.setScore(score);
        s.setFeedback(feedback);
        return submissionRepository.save(s);
    }

    public void delete(Long id) { submissionRepository.deleteById(id); }
}


