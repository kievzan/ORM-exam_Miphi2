package ru.kievsan.edu.controller;

import ru.kievsan.edu.dto.SubmissionDto;
import ru.kievsan.edu.dto.SubmissionRequest;
import ru.kievsan.edu.mapper.SubmissionMapper;
import ru.kievsan.edu.model.Assignment;
import ru.kievsan.edu.model.Submission;
import ru.kievsan.edu.model.User;
import ru.kievsan.edu.repository.AssignmentRepository;
import ru.kievsan.edu.repository.UserRepository;
import ru.kievsan.edu.service.SubmissionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public SubmissionController(SubmissionService submissionService, AssignmentRepository assignmentRepository, UserRepository userRepository) {
        this.submissionService = submissionService;
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<SubmissionDto> findAll() { return submissionService.findAll().stream().map(SubmissionMapper::toDto).collect(Collectors.toList()); }

    @GetMapping("/{id}")
    public SubmissionDto getById(@PathVariable Long id) { return SubmissionMapper.toDto(submissionService.getById(id)); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SubmissionDto create(@Valid @RequestBody SubmissionRequest request) {
        Assignment assignment = assignmentRepository.findById(request.getAssignmentId()).orElseThrow();
        User student = userRepository.findById(request.getStudentId()).orElseThrow();
        Submission created = submissionService.create(SubmissionMapper.fromRequest(request, assignment, student));
        return SubmissionMapper.toDto(created);
    }

    @PatchMapping("/{id}/grade")
    public SubmissionDto grade(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Integer score = body.get("score") != null ? (Integer) body.get("score") : null;
        String feedback = body.get("feedback") != null ? body.get("feedback").toString() : null;
        return SubmissionMapper.toDto(submissionService.grade(id, score, feedback));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { submissionService.delete(id); }
}


