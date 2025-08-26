package com.devsenior.cdiaz.evaluation.model.entity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    private String title;
    private String description;
    private Double grade;
    private QuestionType type;

    private List<Option> options;


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Option {
        String description;
        Boolean isAnswer;
    }
}
