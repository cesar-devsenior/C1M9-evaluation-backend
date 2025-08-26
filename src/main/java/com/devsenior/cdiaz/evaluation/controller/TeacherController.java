package com.devsenior.cdiaz.evaluation.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.cdiaz.evaluation.model.dto.ExamDto;
import com.devsenior.cdiaz.evaluation.service.TeacherService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final TeacherService teacherService;
    
    @GetMapping("/{code}/exams")
    public List<ExamDto> myExams(@PathVariable Long code) {
        return teacherService.listExams(code);
    }

    @PostMapping("/{code}/exams")
    public ExamDto createExam(@RequestBody ExamDto entity) {
        
        return entity;
    }
    
    
}
