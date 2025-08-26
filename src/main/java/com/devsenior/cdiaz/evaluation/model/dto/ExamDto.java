package com.devsenior.cdiaz.evaluation.model.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ExamDto(
    String id,
    String title,
    LocalDateTime initialDate,
    LocalDateTime finalDate,
    List<QuestionDto> questions){

        public record QuestionDto(
            String title,
            String description,
            String type,
            Double grade,
            List<OptionDto> options
        ) {
        }

        public record OptionDto(
            String description,
            Boolean isAnswer
        ) {
        }
}
