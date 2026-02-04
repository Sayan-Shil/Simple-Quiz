package com.sayan.micro.questionservice.controller;

import com.sayan.micro.questionservice.entities.Question;
import com.sayan.micro.questionservice.services.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/question")
public class QuestionController {

    private final QuestionService questionService;

    // CREATE question
    @PostMapping
    public ResponseEntity<Question> createQuestion(@RequestBody Question question) {
        Question savedQuestion = questionService.createQuestion(question);
        return new ResponseEntity<>(savedQuestion, HttpStatus.CREATED);
    }

    // GET all questions
    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/quiz/{id}")
    public ResponseEntity<List<Question>> getAllQuizQuestions(@PathVariable String id) {
        List<Question> questions = questionService.getAllQuizQuestion(Long.parseLong(id));
        return ResponseEntity.ok(questions);
    }

    // GET question by id
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
        Question question = questionService.getQuestion(id);
        return ResponseEntity.ok(question);
    }
}
