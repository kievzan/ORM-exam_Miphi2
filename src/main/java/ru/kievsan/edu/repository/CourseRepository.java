package ru.kievsan.edu.repository;

import ru.kievsan.edu.model.Course;
import ru.kievsan.edu.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTeacher(User teacher);
    List<Course> findByCategory_Name(String name);
}


