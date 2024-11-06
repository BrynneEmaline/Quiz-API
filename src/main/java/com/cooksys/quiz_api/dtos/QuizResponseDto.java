package com.cooksys.quiz_api.dtos;

import java.sql.Timestamp;
import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class QuizResponseDto {

  private Long id;

  private String name;

  private Timestamp created;

  public List<QuestionResponseDto> questions;

}
