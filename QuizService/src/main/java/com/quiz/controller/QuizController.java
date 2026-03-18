package com.quiz.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.quiz.entity.Quiz;
import com.quiz.service.QuizService;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

	private final QuizService quizService;
	
	public QuizController(QuizService quizService) {
		this.quizService=quizService;
	}
	
	@PostMapping
	public ResponseEntity<Quiz> add(@RequestBody Quiz quiz){
		Quiz saveQuiz=quizService.add(quiz);
		return new ResponseEntity<>(saveQuiz,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Quiz>> getAllQuiz(){
		List<Quiz> getAllQuiz= quizService.getAllQuiz();
		return new ResponseEntity<>(getAllQuiz,HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Quiz> getById(@PathVariable Long id){
		Quiz quizId=quizService.getById(id);
		return new ResponseEntity<Quiz>(quizId,HttpStatus.OK);
	}
}
