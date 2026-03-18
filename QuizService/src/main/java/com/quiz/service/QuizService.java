package com.quiz.service;

import java.util.List;

import com.quiz.entity.Quiz;

public interface QuizService {
	//create
	Quiz add(Quiz quiz);
	
	//get all
	List<Quiz> getAllQuiz();
	
	//get by id
	
	Quiz getById(Long id); 
	
}
