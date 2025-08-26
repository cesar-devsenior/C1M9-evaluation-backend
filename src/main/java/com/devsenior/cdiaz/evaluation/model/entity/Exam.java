package com.devsenior.cdiaz.evaluation.model.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "examenes")
public class Exam {
    @Id
    private String id;

    private User teacher;
    
    private String title;
    private String description;
    private LocalDateTime initialDate;
    private LocalDateTime finalDate;

    private List<Question> questions;
}
