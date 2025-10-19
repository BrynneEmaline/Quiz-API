package com.cooksys.quiz_api.dtos;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter

public class QuizRequestDto {

    private String name;

    private List<QuestionRequestDto> questions;
}
