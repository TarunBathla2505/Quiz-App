package com.example.quiz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;


public class QuizSubmissionDTO {
    private Long quizId;
    private Map<Long, String> answers;


    public Long getQuizId() {
        return quizId;
    }

    public void setQuizId(Long quizId) {
        this.quizId = quizId;
    }

    public Map<Long, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Long, String> answers) {
        this.answers = answers;
    }

    public QuizSubmissionDTO(Long quizId, Map<Long, String> answers) {
        this.quizId = quizId;
        this.answers = answers;
    }

    public QuizSubmissionDTO() {
    }
}
