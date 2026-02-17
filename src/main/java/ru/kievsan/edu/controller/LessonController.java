package ru.kievsan.edu.controller;

import ru.kievsan.edu.dto.LessonDto;
import ru.kievsan.edu.dto.LessonRequest;
import ru.kievsan.edu.mapper.LessonMapper;
import ru.kievsan.edu.model.Lesson;
import ru.kievsan.edu.model.Module;
import ru.kievsan.edu.repository.ModuleRepository;
import ru.kievsan.edu.service.LessonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    private final LessonService lessonService;
    private final ModuleRepository moduleRepository;

    public LessonController(LessonService lessonService, ModuleRepository moduleRepository) {
        this.lessonService = lessonService;
        this.moduleRepository = moduleRepository;
    }

    @GetMapping
    public List<LessonDto> findAll() { return lessonService.findAll().stream().map(LessonMapper::toDto).collect(Collectors.toList()); }

    @GetMapping("/{id}")
    public LessonDto getById(@PathVariable Long id) { return LessonMapper.toDto(lessonService.getById(id)); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LessonDto create(@Valid @RequestBody LessonRequest request) {
        Module module = moduleRepository.findById(request.getModuleId()).orElseThrow();
        Lesson created = lessonService.create(LessonMapper.fromRequest(request, module));
        return LessonMapper.toDto(created);
    }

    @PutMapping("/{id}")
    public LessonDto update(@PathVariable Long id, @Valid @RequestBody LessonRequest request) {
        Lesson existing = lessonService.getById(id);
        Module module = moduleRepository.findById(request.getModuleId()).orElseThrow();
        LessonMapper.updateEntity(existing, request, module);
        return LessonMapper.toDto(lessonService.update(id, existing));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { lessonService.delete(id); }
}


