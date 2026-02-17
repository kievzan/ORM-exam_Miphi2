package ru.kievsan.edu.mapper;

import ru.kievsan.edu.dto.AnswerOptionDto;
import ru.kievsan.edu.dto.AnswerOptionRequest;
import ru.kievsan.edu.model.AnswerOption;
import ru.kievsan.edu.model.Question;

public class AnswerOptionMapper {
    public static AnswerOptionDto toDto(AnswerOption o) {
        AnswerOptionDto dto = new AnswerOptionDto();
        dto.setId(o.getId());
        dto.setQuestionId(o.getQuestion() != null ? o.getQuestion().getId() : null);
        dto.setText(o.getText());
        dto.setCorrect(o.isCorrect());
        return dto;
    }

    public static AnswerOption fromRequest(AnswerOptionRequest request, Question q) {
        AnswerOption o = new AnswerOption();
        o.setQuestion(q);
        o.setText(request.getText());
        o.setCorrect(request.isCorrect());
        return o;
    }
}


