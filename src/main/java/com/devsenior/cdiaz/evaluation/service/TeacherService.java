package com.devsenior.cdiaz.evaluation.service;

import java.util.List;

import com.devsenior.cdiaz.evaluation.model.dto.ExamDto;

public interface TeacherService {
    List<ExamDto> listExams(Long teacher);
}
