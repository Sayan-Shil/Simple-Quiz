package com.sayan.micro.questionservice.services.impl;

import com.sayan.micro.questionservice.entities.Question;
import com.sayan.micro.questionservice.repository.QuestionRepository;
import com.sayan.micro.questionservice.services.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;

    @Override
    public Question createQuestion(Question question) {
        return questionRepository.save(question);
    }

    @Override
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    @Override
    public Question getQuestion(Long id) {
        return questionRepository.findById(id).orElseThrow(()->new RuntimeException("Question Exception"));
    }

    @Override
    public List<Question> getAllQuizQuestion(Long id) {
        return questionRepository.findByQuizId(id);
    }
}
