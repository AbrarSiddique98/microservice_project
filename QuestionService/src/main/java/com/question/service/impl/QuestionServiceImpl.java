package com.question.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.question.entity.Question;
import com.question.repo.QuestionRepo;
import com.question.service.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService{

	private final QuestionRepo questionRepo;
	
	public QuestionServiceImpl(QuestionRepo questionRepo) {
		this.questionRepo=questionRepo;
	}

	@Override
	public Question create(Question question) {
		// TODO Auto-generated method stub
		return questionRepo.save(question);
	}

	@Override
	public List<Question> getAll() {
		// TODO Auto-generated method stub
		return questionRepo.findAll();
	}

	@Override
	public Question getById(Long questionId) {
		// TODO Auto-generated method stub
		return questionRepo.findById(questionId).
				orElseThrow(()-> new RuntimeException("Question id not found "+questionId));
	}

	@Override
	public List<Question> getByQuizId(Long quizId) {
		// TODO Auto-generated method stub
		return questionRepo.findByQuizId(quizId);//custom jpa repo
	}
	
	
}
