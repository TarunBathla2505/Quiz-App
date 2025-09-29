package com.example.quiz.services;

import com.example.quiz.dto.QuestionDTO;
import com.example.quiz.dto.QuizDTO;
import com.example.quiz.dto.QuizResultDTO;
import com.example.quiz.dto.QuizSubmissionDTO;
import com.example.quiz.entities.Question;
import com.example.quiz.entities.Quiz;
import com.example.quiz.repositories.QuizRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public Quiz createQuiz(Quiz quiz) {
        for (Question q : quiz.getQuestions()) {
            q.setQuiz(quiz);
        }
        return quizRepository.save(quiz);
    }

    public List<QuizDTO> getAllQuizzes() {
        return quizRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    public Optional<QuizDTO> getQuiz(Long id) {
        return quizRepository.findById(id)
                .map(this::convertToDTO);
    }

    public QuizResultDTO submitQuiz(QuizSubmissionDTO submission) {
        Quiz quiz = quizRepository.findById(submission.getQuizId())
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        int total = quiz.getQuestions().size();
        int correct = 0;

        for (Question q : quiz.getQuestions()) {
            String userAnswer = submission.getAnswers().get(q.getId());
            if (userAnswer != null && userAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {
                correct++;
            }
        }

        return new QuizResultDTO(total, correct, (correct * 100.0) / total);
    }

    private QuizDTO convertToDTO(Quiz quiz) {
        List<QuestionDTO> questions = quiz.getQuestions().stream()
                .map(q -> new QuestionDTO(q.getId(), q.getText(), q.getOptions()))
                .toList();
        return new QuizDTO(quiz.getId(), quiz.getTitle(), questions);
    }
}
