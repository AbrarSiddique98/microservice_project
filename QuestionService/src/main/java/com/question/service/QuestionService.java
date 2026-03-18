package com.question.service;

import java.util.List;

import com.question.entity.Question;

public interface QuestionService {

	Question create(Question question);
	
	List<Question> getAll();
	
	Question getById(Long questionId);
	
	List<Question> getByQuizId(Long quizId);
}
