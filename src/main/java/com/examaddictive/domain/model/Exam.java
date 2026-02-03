package com.examaddictive.domain.model;

import java.time.Instant;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Exam {
    private String id;
    private String title;
    private String description;
    private List<String> tags;
    private List<Question> questions;
    private Instant createdAt;
    private Long version;

    public int getQuestionCount() {
        return questions != null ? questions.size() : 0;
    }
}
