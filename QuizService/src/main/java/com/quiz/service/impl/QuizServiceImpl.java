package com.quiz.service.impl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.quiz.entity.Quiz;
import com.quiz.repo.QuizRepo;
import com.quiz.service.QuestionClient;
import com.quiz.service.QuizService;

@Service
public class QuizServiceImpl implements QuizService{

	private final QuizRepo quizRepo;	
	
	private final QuestionClient questionClient;
	
	

	public QuizServiceImpl(QuizRepo quizRepo, QuestionClient questionClient) {
	
		this.quizRepo = quizRepo;
		this.questionClient = questionClient;
	}

	@Override
	public Quiz add(Quiz quiz) {
		// TODO Auto-generated method stub
		return quizRepo.save(quiz);
	}

	@Override
	public List<Quiz> getAllQuiz() {
		
		List<Quiz> quezz = quizRepo.findAll();
			List<Quiz> collect = quezz.stream().map(quiz->{
				quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
				return quiz;
			}).collect(Collectors.toList());
			return collect;
	}

	@Override
	public Quiz getById(Long id) {
		// TODO Auto-generated method stub
		Quiz quiz = quizRepo.findById(id).
				orElseThrow(()-> new  RuntimeException("Quiz id not found "+id));
		quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
		return quiz;
	}

}
