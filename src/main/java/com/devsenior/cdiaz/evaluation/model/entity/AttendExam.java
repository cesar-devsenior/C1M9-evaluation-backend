package com.devsenior.cdiaz.evaluation.model.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "diligenciamiento")
public class AttendExam {
    @Id
    private String id;

    private User student;
    private Exam exam;
    private LocalDateTime attendDate;
    private Boolean finished;


    @Data
    public static class Answer {
        private Question question;

        Double grade;
        String comment;
        Boolean isGraded;

        private String openAnswer;
        private Question.Option optionAnswer;
    }

}
