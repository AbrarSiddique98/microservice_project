package com.quiz.entity;

public class Question {
	private Long questionId;

    private String question;

    private Long quizId;

    // Default Constructor
    public Question() {}

    // Parameterized Constructor
    public Question(Long questionId, String question,Long quizId) {
        this.questionId = questionId;
        this.question = question;
        this.quizId=quizId;

    }

    // Getters and Setters
    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

	public Long getQuizId() {
		return quizId;
	}

	public void setQuizId(Long quizId) {
		this.quizId = quizId;
	}

  

}
