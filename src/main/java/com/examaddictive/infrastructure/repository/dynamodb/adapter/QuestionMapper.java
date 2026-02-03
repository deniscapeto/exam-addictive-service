package com.examaddictive.infrastructure.repository.dynamodb.adapter;

import static org.mapstruct.factory.Mappers.getMapper;

import com.examaddictive.domain.model.Question;
import com.examaddictive.infrastructure.repository.dynamodb.model.QuestionDto;
import org.mapstruct.Mapper;

@Mapper(uses = {OptionMapper.class})
public interface QuestionMapper {

    QuestionMapper INSTANCE = getMapper(QuestionMapper.class);

    QuestionDto toDto(Question question);

    Question toDomain(QuestionDto questionDto);
}
