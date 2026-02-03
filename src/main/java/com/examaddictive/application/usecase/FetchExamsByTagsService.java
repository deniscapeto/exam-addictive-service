package com.examaddictive.application.usecase;

import com.examaddictive.domain.model.Exam;
import com.examaddictive.domain.repository.ExamRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FetchExamsByTagsService {

    private final ExamRepository examRepository;

    public List<Exam> execute(List<String> tags) {
        if (tags == null || tags.isEmpty()) {
            return examRepository.findAll();
        }
        return examRepository.findByTags(tags);
    }
}
