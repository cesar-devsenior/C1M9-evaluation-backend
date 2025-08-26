package com.devsenior.cdiaz.evaluation.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.devsenior.cdiaz.evaluation.model.entity.AttendExam;

public interface AttendExamRepository extends MongoRepository<AttendExam, String> {
    
}
