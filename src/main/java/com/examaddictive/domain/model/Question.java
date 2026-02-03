package com.examaddictive.domain.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    private Integer id;
    private String question;
    private List<Option> options;
    private String correctAnswer;
    private String explanation;
}
