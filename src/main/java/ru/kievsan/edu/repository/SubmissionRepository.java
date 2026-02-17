package ru.kievsan.edu.repository;

import ru.kievsan.edu.model.Assignment;
import ru.kievsan.edu.model.Submission;
import ru.kievsan.edu.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByAssignment(Assignment assignment);
    List<Submission> findByStudent(User student);
    Optional<Submission> findByStudentAndAssignment(User student, Assignment assignment);
}


