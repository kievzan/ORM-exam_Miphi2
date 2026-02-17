package ru.kievsan.edu.repository;

import ru.kievsan.edu.model.Course;
import ru.kievsan.edu.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModuleRepository extends JpaRepository<Module, Long> {
    List<Module> findByCourseOrderByOrderIndexAsc(Course course);
}


