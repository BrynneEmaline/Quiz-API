package com.cooksys.quiz_api.services;

import java.util.List;

import com.cooksys.quiz_api.dtos.QuestionRequestDto;
import com.cooksys.quiz_api.dtos.QuestionResponseDto;
import com.cooksys.quiz_api.dtos.QuizRequestDto;
import com.cooksys.quiz_api.dtos.QuizResponseDto;
import org.springframework.http.ResponseEntity;

public interface QuizService {

  List<QuizResponseDto> getAllQuizzes();
  QuizResponseDto createQuiz(QuizRequestDto quizRequestDto);
  QuizResponseDto deleteQuiz(String name);
  QuizResponseDto updateQuizName(String name, String newName);
  QuestionResponseDto getRandomQuestion(String name);
  QuizResponseDto addQuestion(String name, QuestionRequestDto questionResponseDto);
  QuestionResponseDto deleteQuestion(String name, Long questionID);

}
