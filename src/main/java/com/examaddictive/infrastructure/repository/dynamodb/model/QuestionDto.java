package com.examaddictive.infrastructure.repository.dynamodb.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class QuestionDto {
    private Integer id;
    private String question;
    private List<OptionDto> options;
    private String correctAnswer;
    private String explanation;
}
