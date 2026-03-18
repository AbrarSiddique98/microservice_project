package com.question.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.question.entity.Question;
import com.question.service.QuestionService;

@RestController
@RequestMapping("/api/question")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public ResponseEntity<Question> add(@RequestBody Question question) {
        Question question2 = questionService.create(question);
        return new ResponseEntity<>(question2, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Question>> getAll() {
        List<Question> all = questionService.getAll();
        return new ResponseEntity<>(all, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Question> getById(@PathVariable("id") Long questionId) {
        Question byId = questionService.getById(questionId);
        return new ResponseEntity<>(byId, HttpStatus.OK);
    }
    
    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<Question>> getByQuizId(@PathVariable Long quizId){
    	List<Question> byQuizId = questionService.getByQuizId(quizId);
    	return new ResponseEntity<>(byQuizId,HttpStatus.OK);
    }
    
}