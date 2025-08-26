package com.devsenior.cdiaz.evaluation.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.devsenior.cdiaz.evaluation.model.entity.Exam;

public interface ExamRepository extends MongoRepository<Exam, String> {
    List<Exam> findAllByTeacherCode(Long code);
}
