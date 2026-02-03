package com.examaddictive.infrastructure.repository.dynamodb.adapter;

import static org.mapstruct.factory.Mappers.getMapper;

import com.examaddictive.domain.model.Option;
import com.examaddictive.infrastructure.repository.dynamodb.model.OptionDto;
import org.mapstruct.Mapper;

@Mapper
public interface OptionMapper {

    OptionMapper INSTANCE = getMapper(OptionMapper.class);

    OptionDto toDto(Option option);

    Option toDomain(OptionDto optionDto);
}
