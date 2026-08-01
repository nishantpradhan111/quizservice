package com.poo.pee.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.poo.pee.model.Question;

public interface QuestionService {
	public ResponseEntity<List<Question>> getAllQuestions();

	public ResponseEntity<List<Question>> getQuestionsById(String category);

	public ResponseEntity<String> addQuestion(Question question);

	public ResponseEntity<String> deleteQuestionById(Integer id);
}
