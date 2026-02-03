package com.examaddictive.web.adapter;

import static org.mapstruct.factory.Mappers.getMapper;

import com.examaddictive.domain.model.Exam;
import com.examaddictive.web.model.ExamDetailResponse;
import com.examaddictive.web.model.ExamSummaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface ExamResponseMapper {

    ExamResponseMapper INSTANCE = getMapper(ExamResponseMapper.class);

    @Mapping(target = "questionCount", expression = "java(exam.getQuestionCount())")
    ExamSummaryResponse toSummaryResponse(Exam exam);

    ExamDetailResponse toDetailResponse(Exam exam);
}
