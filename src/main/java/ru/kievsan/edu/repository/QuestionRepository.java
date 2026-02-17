package ru.kievsan.edu.repository;

import ru.kievsan.edu.model.Question;
import ru.kievsan.edu.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByQuiz(Quiz quiz);
}


