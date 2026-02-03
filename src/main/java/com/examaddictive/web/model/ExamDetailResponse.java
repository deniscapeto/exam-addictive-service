package com.examaddictive.web.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamDetailResponse {
    private String id;
    private String title;
    private String description;
    private List<String> tags;
    private List<QuestionResponse> questions;
}
