package com.examaddictive.infrastructure.repository.dynamodb.adapter;

import static org.mapstruct.factory.Mappers.getMapper;

import com.examaddictive.domain.model.Exam;
import com.examaddictive.infrastructure.repository.dynamodb.model.ExamDto;
import org.mapstruct.Mapper;

@Mapper(uses = {QuestionMapper.class})
public interface ExamMapper {

    ExamMapper INSTANCE = getMapper(ExamMapper.class);

    ExamDto toDto(Exam exam);

    Exam toDomain(ExamDto examDto);
}
