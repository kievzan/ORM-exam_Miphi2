package ru.kievsan.edu.repository;

import ru.kievsan.edu.model.Course;
import ru.kievsan.edu.model.CourseReview;
import ru.kievsan.edu.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseReviewRepository extends JpaRepository<CourseReview, Long> {
    List<CourseReview> findByCourse(Course course);
    List<CourseReview> findByStudent(User student);
}


