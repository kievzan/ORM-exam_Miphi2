package ru.kievsan.edu.service;

import ru.kievsan.edu.model.AnswerOption;
import ru.kievsan.edu.model.Question;
import ru.kievsan.edu.model.Quiz;
import ru.kievsan.edu.model.QuizSubmission;
import ru.kievsan.edu.model.User;
import ru.kievsan.edu.repository.QuizRepository;
import ru.kievsan.edu.repository.QuizSubmissionRepository;
import ru.kievsan.edu.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@Transactional
public class QuizSubmissionService {
    private final QuizSubmissionRepository quizSubmissionRepository;
    private final QuizRepository quizRepository;
    private final UserRepository userRepository;

    public QuizSubmissionService(QuizSubmissionRepository quizSubmissionRepository, QuizRepository quizRepository, UserRepository userRepository) {
        this.quizSubmissionRepository = quizSubmissionRepository;
        this.quizRepository = quizRepository;
        this.userRepository = userRepository;
    }

    public List<QuizSubmission> findAll() { return quizSubmissionRepository.findAll(); }

    public QuizSubmission getById(Long id) { return quizSubmissionRepository.findById(id).orElseThrow(() -> new NoSuchElementException("QuizSubmission not found")); }

    public QuizSubmission create(QuizSubmission qs) { return quizSubmissionRepository.save(qs); }

    public QuizSubmission takeQuiz(Long quizId, Long studentId, Map<Long, Long> answers) {
        Quiz quiz = quizRepository.findById(quizId).orElseThrow(() -> new NoSuchElementException("Quiz not found"));
        User student = userRepository.findById(studentId).orElseThrow(() -> new NoSuchElementException("Student not found"));
        
        // Force lazy loading of questions and options within transaction
        List<Question> questions = quiz.getQuestions();
        int totalQuestions = questions.size();
        int correctAnswers = 0;
        
        for (Question question : questions) {
            Long selectedOptionId = answers.get(question.getId());
            if (selectedOptionId != null) {
                // Force lazy loading of options
                List<AnswerOption> options = question.getOptions();
                for (AnswerOption option : options) {
                    if (option.getId().equals(selectedOptionId) && option.isCorrect()) {
                        correctAnswers++;
                        break;
                    }
                }
            }
        }
        
        int score = totalQuestions > 0 ? (correctAnswers * 100) / totalQuestions : 0;
        
        QuizSubmission submission = new QuizSubmission();
        submission.setQuiz(quiz);
        submission.setStudent(student);
        submission.setScore(score);
        return quizSubmissionRepository.save(submission);
    }

    public void delete(Long id) { quizSubmissionRepository.deleteById(id); }
}


