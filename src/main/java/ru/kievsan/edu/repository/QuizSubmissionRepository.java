package ru.kievsan.edu.repository;

import ru.kievsan.edu.model.Quiz;
import ru.kievsan.edu.model.QuizSubmission;
import ru.kievsan.edu.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizSubmissionRepository extends JpaRepository<QuizSubmission, Long> {
    List<QuizSubmission> findByQuiz(Quiz quiz);
    List<QuizSubmission> findByStudent(User student);
}


