package com.devsenior.cdiaz.evaluation.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.devsenior.cdiaz.evaluation.model.dto.ExamDto;
import com.devsenior.cdiaz.evaluation.model.entity.Exam;
import com.devsenior.cdiaz.evaluation.model.entity.Question;
import com.devsenior.cdiaz.evaluation.model.entity.QuestionType;

@Mapper(componentModel = "spring")
public interface ExamMapper {

    /**
     * Convierte una entidad Exam a ExamDto
     * @param exam Entidad Exam
     * @return DTO de respuesta
     */
    @Mapping(target = "questions", source = "questions", qualifiedByName = "questionsToQuestionDtos")
    ExamDto toDto(Exam exam);

    /**
     * Convierte una lista de Question a una lista de QuestionDto
     * @param questions Lista de entidades Question
     * @return Lista de QuestionDto
     */
    @Named("questionsToQuestionDtos")
    default List<ExamDto.QuestionDto> questionsToQuestionDtos(List<Question> questions) {
        if (questions == null) {
            return null;
        }
        return questions.stream()
                .map(this::questionToQuestionDto)
                .toList();
    }

    /**
     * Convierte una entidad Question a QuestionDto
     * @param question Entidad Question
     * @return QuestionDto
     */
    default ExamDto.QuestionDto questionToQuestionDto(Question question) {
        if (question == null) {
            return null;
        }
        return new ExamDto.QuestionDto(
                question.getTitle(),
                question.getDescription(),
                questionTypeToString(question.getType()),
                question.getGrade(),
                optionsToOptionDtos(question.getOptions())
        );
    }

    /**
     * Convierte una lista de Option a una lista de OptionDto
     * @param options Lista de entidades Option
     * @return Lista de OptionDto
     */
    default List<ExamDto.OptionDto> optionsToOptionDtos(List<Question.Option> options) {
        if (options == null) {
            return null;
        }
        return options.stream()
                .map(this::optionToOptionDto)
                .toList();
    }

    /**
     * Convierte una entidad Option a OptionDto
     * @param option Entidad Option
     * @return OptionDto
     */
    default ExamDto.OptionDto optionToOptionDto(Question.Option option) {
        if (option == null) {
            return null;
        }
        return new ExamDto.OptionDto(
                option.getDescription(),
                option.getIsAnswer()
        );
    }

    /**
     * Convierte un QuestionType enum a String
     * @param type QuestionType enum
     * @return String del tipo
     */
    @Named("questionTypeToString")
    default String questionTypeToString(QuestionType type) {
        return type != null ? type.name() : null;
    }
}
