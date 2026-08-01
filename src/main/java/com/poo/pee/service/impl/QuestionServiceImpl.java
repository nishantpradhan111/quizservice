package com.poo.pee.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.poo.pee.dao.QuestionDao;
import com.poo.pee.model.Question;
import com.poo.pee.service.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService{
	@Autowired
	QuestionDao questionDao;
	
	@Override
	public ResponseEntity<List<Question>> getAllQuestions() {
		try {
			return new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
		} catch (Exception e) {
				e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}

	@Override
	public ResponseEntity<List<Question>> getQuestionsById(String category) {		
		try {
			return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
		} catch (Exception e) {
				e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}
	
	

	@Override
	public  ResponseEntity<String> addQuestion(Question question) {
		try {
			questionDao.save(question);
			return new ResponseEntity<>("Success",HttpStatus.CREATED);
		} catch (Exception e) {
				e.printStackTrace();
		}
		return new ResponseEntity<>("",HttpStatus.BAD_REQUEST);
	}

	@Override
	public ResponseEntity<String> deleteQuestionById(Integer id) {
			
		try {
			questionDao.deleteById(id);
			return new ResponseEntity<>("Success",HttpStatus.CREATED);
		} catch (Exception e) {
				e.printStackTrace();
		}
		return new ResponseEntity<>("",HttpStatus.BAD_REQUEST);
	}
	
}
