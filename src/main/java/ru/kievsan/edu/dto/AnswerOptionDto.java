package ru.kievsan.edu.dto;

public class AnswerOptionDto {
    private Long id;
    private Long questionId;
    private String text;
    private boolean correct;

    public void setId(Long id) { this.id = id; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    public void setText(String text) { this.text = text; }
    public void setCorrect(boolean correct) { this.correct = correct; }

    public Long getId() { return id; }
    public String getText() { return text; }
    public Long getQuestionId() { return questionId; }
    public boolean isCorrect() { return correct; }
}


