package ru.kievsan.edu.repository;

import ru.kievsan.edu.model.Assignment;
import ru.kievsan.edu.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByLesson(Lesson lesson);
}


