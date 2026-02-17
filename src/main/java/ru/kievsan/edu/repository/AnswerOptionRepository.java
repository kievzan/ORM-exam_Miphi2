package ru.kievsan.edu.repository;

import ru.kievsan.edu.model.AnswerOption;
import ru.kievsan.edu.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnswerOptionRepository extends JpaRepository<AnswerOption, Long> {
    List<AnswerOption> findByQuestion(Question question);
}


