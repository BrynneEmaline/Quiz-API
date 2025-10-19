package com.cooksys.quiz_api.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import Exceptions.BadRequestException;
import Exceptions.NotFoundException;
import com.cooksys.quiz_api.dtos.QuestionRequestDto;
import com.cooksys.quiz_api.dtos.QuestionResponseDto;
import com.cooksys.quiz_api.dtos.QuizRequestDto;
import com.cooksys.quiz_api.entities.Answer;
import com.cooksys.quiz_api.entities.Question;
import com.cooksys.quiz_api.entities.Quiz;
import com.cooksys.quiz_api.mappers.QuestionMapper;
import com.cooksys.quiz_api.repositories.QuestionRepository;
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
  private final QuestionRepository questionRepository;
  private final QuizMapper quizMapper;
  private final QuestionMapper questionMapper;

  @Override
  public List<QuizResponseDto> getAllQuizzes() {
    // Get all non-deleted quizzes from the repository.
    // Map the quizzes to DTOs and return them.
    return quizMapper.entitiesToDtos(quizRepository.findAllByDeletedFalse());
  }

  @Override
  public QuizResponseDto createQuiz(QuizRequestDto quizRequestDto) {

    if (quizRequestDto.getName() == null) {
      throw new BadRequestException("A name is required for the new quiz to be created");
    }

    if (quizRequestDto.getQuestions() == null) {
      throw new BadRequestException("The quiz is required to have questions");
    }

   Optional<Quiz> optionalQuiz = quizRepository.findByName(quizRequestDto.getName());
   Quiz quiz;

   if (optionalQuiz.isPresent()) {
     quiz = optionalQuiz.get();

     if (!quiz.isDeleted()) {
       throw new BadRequestException("A quiz with that name already exists");
     }

     quiz.setDeleted(false);
     quiz.getQuestions().clear();
     quiz.getQuestions().addAll(quizMapper.dtoToEntity(quizRequestDto).getQuestions());

   } else {
     quiz = quizMapper.dtoToEntity(quizRequestDto);
   }

   for (Question question: quiz.getQuestions()) {
     question.setDeleted(false);
     question.setQuiz(quiz);

     for (Answer answer: question.getAnswers()) {
       answer.setQuestion(question);
     }
   }

    quiz = quizRepository.saveAndFlush(quiz);

   return quizMapper.entityToDto(quiz);

  }

  @Override
  public QuizResponseDto deleteQuiz(String name) {
    Quiz quiz = quizRepository.findByName(name)
            .orElseThrow(() -> new NotFoundException("Quiz not found: " + name));

    if (quiz.isDeleted()) {
      throw new BadRequestException("Quiz already deleted");
    }

    quiz.setDeleted(true);

    List<Question> questions = quiz.getQuestions();
    if (questions != null) {
      for (Question question : questions) {
        question.setDeleted(true);
      }
    }
    quizRepository.saveAndFlush(quiz);
    return (quizMapper.entityToDto(quiz));
  }

  @Override
  public QuizResponseDto updateQuizName(String name, String newName) {
    Quiz quiz = quizRepository.findByName(name)
            .orElseThrow(() -> new NotFoundException("Quiz with that name not found "));

    if (quiz.isDeleted()) {
      throw new BadRequestException("Quiz is not currently active");
    }

    Optional<Quiz> existingQuiz = quizRepository.findByName(newName);

    if (existingQuiz.isPresent() && !existingQuiz.get().isDeleted()) {
      throw new BadRequestException("A quiz with that name already exists");
    }

    quiz.setName(newName);
    quizRepository.saveAndFlush(quiz);

    return quizMapper.entityToDto(quiz);
  }

  @Override
  public QuestionResponseDto getRandomQuestion(String name) {
    Quiz quiz = quizRepository.findByName(name)
            .orElseThrow(() -> new NotFoundException("Quiz with that name not found "));


    if (quiz.isDeleted()) {
      throw new BadRequestException("That quiz is currently inactive");
    }

    List<Question> activeQuestions = questionRepository.findAllByQuizAndDeletedFalse(quiz);

    if (activeQuestions.isEmpty()) {
      throw new BadRequestException("No active questions available for this quiz");
    }

    Random rand = new Random();
    Question randomQuestion = activeQuestions.get(rand.nextInt(activeQuestions.size()));

    return questionMapper.entityToDto(randomQuestion);

  }

  @Override
  public QuizResponseDto addQuestion(String name, QuestionRequestDto questionRequestDto) {
    Quiz quiz = quizRepository.findByName(name)
            .orElseThrow(() -> new NotFoundException("Quiz with that name not found "));

    if (quiz.isDeleted()) {
      throw new BadRequestException("Quiz is inactive");
    }

    Question question = questionMapper.dtoToEntity(questionRequestDto);
    question.setQuiz(quiz);

    for (Answer answer : question.getAnswers()) {
      answer.setQuestion(question);
    }
    quiz.getQuestions().add(question);
    quizRepository.saveAndFlush(quiz);

    return quizMapper.entityToDto(quiz);
  }

  @Override
  public QuestionResponseDto deleteQuestion(String name, Long questionID) {
    Quiz quiz = quizRepository.findByName(name)
            .orElseThrow(() -> new NotFoundException("Quiz with that name not found "));

    Question question = questionRepository.findById(questionID)
            .orElseThrow(() -> new NotFoundException("Question with that ID not found"));

    if (quiz.isDeleted()) {
      throw new BadRequestException("This quiz is already inactive");
    }

    if (question.isDeleted()) {
      throw new BadRequestException("This question is already inactive");
    }

    question.setDeleted(true);
    questionRepository.saveAndFlush(question);

    return questionMapper.entityToDto(question);

  }

}
