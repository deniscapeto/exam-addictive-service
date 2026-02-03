package com.examaddictive.web.controller;

import com.examaddictive.application.usecase.FetchExamByIdService;
import com.examaddictive.application.usecase.FetchExamsByTagsService;
import com.examaddictive.web.adapter.ExamResponseMapper;
import com.examaddictive.web.model.ExamDetailResponse;
import com.examaddictive.web.model.ExamSummaryResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/exams")
@RequiredArgsConstructor
public class ExamController {

    private final FetchExamsByTagsService fetchExamsByTagsService;
    private final FetchExamByIdService fetchExamByIdService;

    @GetMapping
    public ResponseEntity<List<ExamSummaryResponse>> getExamsByTags(
            @RequestParam(required = false) List<String> tags) {
        var exams = fetchExamsByTagsService.execute(tags);
        var response = exams.stream()
                .map(ExamResponseMapper.INSTANCE::toSummaryResponse)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{examId}")
    public ResponseEntity<ExamDetailResponse> getExamById(@PathVariable String examId) {
        var exam = fetchExamByIdService.execute(examId);
        var response = ExamResponseMapper.INSTANCE.toDetailResponse(exam);
        return ResponseEntity.ok(response);
    }
}
