package ru.kievsan.edu.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AnswerOptionRequest {
    @NotNull
    private Long questionId;
    @NotBlank
    private String text;
    private boolean correct;

    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    public void setText(String text) { this.text = text; }
    public void setCorrect(boolean correct) { this.correct = correct; }

    public Long getQuestionId() { return questionId; }
    public String getText() { return text; }
    public boolean isCorrect() { return correct; }
}


