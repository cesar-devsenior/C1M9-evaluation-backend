package com.devsenior.cdiaz.evaluation.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.cdiaz.evaluation.mapper.ExamMapper;
import com.devsenior.cdiaz.evaluation.model.dto.ExamDto;
import com.devsenior.cdiaz.evaluation.repository.ExamRepository;
import com.devsenior.cdiaz.evaluation.service.TeacherService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class TeacherServiceImpl implements TeacherService {

    private final ExamRepository examRepository;
    private final ExamMapper examMapper;

    @Override
    public List<ExamDto> listExams(Long teacher) {
        return examRepository.findAllByTeacherCode(teacher).stream()
                .map(examMapper::toDto)
                .toList();
    }
}
