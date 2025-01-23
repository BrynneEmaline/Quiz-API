package com.cooksys.quiz_api.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cooksys.quiz_api.dtos.QuizResponseDto;
import com.cooksys.quiz_api.mappers.QuizMapper;
import com.cooksys.quiz_api.repositories.QuizRepository;
import com.cooksys.quiz_api.services.QuizService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuizServiceImpl implements QuizService {

  private final QuizRepository quizRepository;
  private final QuizMapper quizMapper;

  @Override
  public List<QuizResponseDto> getAllQuizzes() {
    // Get all non-deleted quizzes from the repository.
    // Map the quizzes to DTOs and return them.
    return quizMapper.entitiesToDtos(quizRepository.findAllByDeletedFalse());
  }

}
