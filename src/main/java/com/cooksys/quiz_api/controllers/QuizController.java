package com.cooksys.quiz_api.controllers;

import java.util.List;

import Exceptions.BadRequestException;
import Exceptions.NotFoundException;
import com.cooksys.quiz_api.dtos.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.cooksys.quiz_api.services.QuizService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/quiz")
public class QuizController {

  private final QuizService quizService;

  @GetMapping
  public List<QuizResponseDto> getAllQuizzes() {
    return quizService.getAllQuizzes();
  }

  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(BadRequestException.class)
  public ErrorDto handleBadRequestException(HttpServletRequest request, BadRequestException badRequestException) {
    return new ErrorDto(badRequestException.getMessage());
  }

  @ResponseStatus(HttpStatus.NOT_FOUND)
  @ExceptionHandler(NotFoundException.class)
  public ErrorDto handleNotFoundException(HttpServletRequest request, NotFoundException notFoundException) {
    return new ErrorDto(notFoundException.getMessage());
  }
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public QuizResponseDto createQuiz(@RequestBody QuizRequestDto quizRequestDto) {
    return quizService.createQuiz(quizRequestDto);

  }

  @DeleteMapping("/{name}")
  public QuizResponseDto deleteQuiz (@PathVariable String name ) {
    return quizService.deleteQuiz(name);
  }

  @PatchMapping("/{name}/rename/{newName}")
  public QuizResponseDto updateQuizName (@PathVariable String name, @PathVariable String newName) {
    return quizService.updateQuizName(name, newName);
  }

  @GetMapping("/{name}/random")
  public QuestionResponseDto getRandomQuestion (@PathVariable String name) {
    return quizService.getRandomQuestion(name);
  }

  @PatchMapping("/{name}/add")
  public QuizResponseDto addQuestion (@PathVariable String name, @RequestBody QuestionRequestDto questionRequestDto) {
    return quizService.addQuestion(name, questionRequestDto);
  }

  @DeleteMapping("/{name}/delete/{questionID}")
  public QuestionResponseDto deleteQuestion (@PathVariable String name, @PathVariable Long questionID) {
    return quizService.deleteQuestion(name, questionID);
  }
}
