package com.examaddictive.domain.repository;

import com.examaddictive.domain.model.Exam;
import java.util.List;
import java.util.Optional;

public interface ExamRepository {

    List<Exam> findByTags(List<String> tags);

    Optional<Exam> findById(String id);

    Exam save(Exam exam);

    List<Exam> findAll();
}
