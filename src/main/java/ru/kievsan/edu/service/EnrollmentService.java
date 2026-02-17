package ru.kievsan.edu.service;

import ru.kievsan.edu.model.Course;
import ru.kievsan.edu.model.Enrollment;
import ru.kievsan.edu.model.User;
import ru.kievsan.edu.repository.CourseRepository;
import ru.kievsan.edu.repository.EnrollmentRepository;
import ru.kievsan.edu.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Transactional
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, UserRepository userRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    public List<Enrollment> findAll() { return enrollmentRepository.findAll(); }

    public Enrollment getById(Long id) {
        return enrollmentRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Enrollment not found"));
    }

    public Enrollment create(Enrollment enrollment) { return enrollmentRepository.save(enrollment); }

    public Enrollment enrollStudent(Long courseId, Long studentId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new NoSuchElementException("Course not found"));
        User student = userRepository.findById(studentId).orElseThrow(() -> new NoSuchElementException("Student not found"));
        
        Optional<Enrollment> existing = enrollmentRepository.findByStudentAndCourse(student, course);
        if (existing.isPresent()) {
            throw new IllegalStateException("Student is already enrolled in this course");
        }
        
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        User student = userRepository.findById(studentId).orElseThrow(() -> new NoSuchElementException("Student not found"));
        return enrollmentRepository.findByStudent(student);
    }

    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new NoSuchElementException("Course not found"));
        return enrollmentRepository.findByCourse(course);
    }

    public Enrollment update(Long id, Enrollment updated) {
        Enrollment existing = getById(id);
        existing.setStudent(updated.getStudent());
        existing.setCourse(updated.getCourse());
        existing.setEnrollDate(updated.getEnrollDate());
        existing.setStatus(updated.getStatus());
        return enrollmentRepository.save(existing);
    }

    public void delete(Long id) { enrollmentRepository.deleteById(id); }
}


