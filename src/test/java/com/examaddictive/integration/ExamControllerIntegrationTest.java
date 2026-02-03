package com.examaddictive.integration;

import static org.assertj.core.api.Assertions.assertThat;

import com.examaddictive.web.model.ExamDetailResponse;
import com.examaddictive.web.model.ExamSummaryResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class ExamControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @LocalServerPort
    private int port;

    private String baseUrl;

    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port + "/api/v1/exams";
    }

    @Test
    @DisplayName("GET /api/v1/exams should return list of exam summaries")
    void getExams_shouldReturnListOfExamSummaries() {
        // When
        ResponseEntity<List<ExamSummaryResponse>> response = restTemplate.exchange(
                baseUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).isNotEmpty();

        ExamSummaryResponse firstExam = response.getBody().get(0);
        assertThat(firstExam.getId()).isEqualTo("oop-fundamentals");
        assertThat(firstExam.getTitle()).isEqualTo("Object-Oriented Programming Fundamentals");
        assertThat(firstExam.getDescription()).isNotEmpty();
        assertThat(firstExam.getTags()).contains("programming", "oop");
        assertThat(firstExam.getQuestionCount()).isEqualTo(10);
    }

    @Test
    @DisplayName("GET /api/v1/exams?tags=oop should return exams matching the tag")
    void getExamsByTags_shouldReturnMatchingExams() {
        // When
        ResponseEntity<List<ExamSummaryResponse>> response = restTemplate.exchange(
                baseUrl + "?tags=oop",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).isNotEmpty();
        assertThat(response.getBody().get(0).getTags()).contains("oop");
    }

    @Test
    @DisplayName("GET /api/v1/exams?tags=nonexistent should return empty list")
    void getExamsByTags_withNonexistentTag_shouldReturnEmptyList() {
        // When
        ResponseEntity<List<ExamSummaryResponse>> response = restTemplate.exchange(
                baseUrl + "?tags=nonexistent-tag",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).isEmpty();
    }

    @Test
    @DisplayName("GET /api/v1/exams/{id} should return full exam with questions")
    void getExamById_shouldReturnFullExamWithQuestions() {
        // When
        ResponseEntity<ExamDetailResponse> response = restTemplate.getForEntity(
                baseUrl + "/oop-fundamentals",
                ExamDetailResponse.class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        ExamDetailResponse exam = response.getBody();
        assertThat(exam.getId()).isEqualTo("oop-fundamentals");
        assertThat(exam.getTitle()).isEqualTo("Object-Oriented Programming Fundamentals");
        assertThat(exam.getQuestions()).hasSize(10);

        // Verify first question structure
        var firstQuestion = exam.getQuestions().get(0);
        assertThat(firstQuestion.getId()).isEqualTo(1);
        assertThat(firstQuestion.getQuestion()).contains("Encapsulation");
        assertThat(firstQuestion.getOptions()).hasSize(5);
        assertThat(firstQuestion.getCorrectAnswer()).isEqualTo("b");
        assertThat(firstQuestion.getExplanation()).isNotEmpty();
    }

    @Test
    @DisplayName("GET /api/v1/exams/{id} with non-existent id should return 404")
    void getExamById_withNonExistentId_shouldReturn404() {
        // When
        ResponseEntity<String> response = restTemplate.getForEntity(
                baseUrl + "/non-existent-exam",
                String.class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
