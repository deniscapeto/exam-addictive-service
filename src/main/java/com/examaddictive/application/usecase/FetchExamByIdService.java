package com.examaddictive.application.usecase;

import com.examaddictive.domain.exception.ExamNotFoundException;
import com.examaddictive.domain.model.Exam;
import com.examaddictive.domain.repository.ExamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FetchExamByIdService {

    private final ExamRepository examRepository;

    public Exam execute(String examId) {
        return examRepository.findById(examId)
                .orElseThrow(() -> new ExamNotFoundException(examId));
    }
}
