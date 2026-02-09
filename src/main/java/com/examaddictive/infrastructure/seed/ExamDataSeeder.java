package com.examaddictive.infrastructure.seed;

import com.examaddictive.domain.model.Exam;
import com.examaddictive.domain.repository.ExamRepository;
import com.examaddictive.infrastructure.loader.ExamFileLoader;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@Profile({"local", "default", "test"})
public class ExamDataSeeder implements CommandLineRunner {

    private final ExamRepository examRepository;
    private final ExamFileLoader examFileLoader;

    @Override
    public void run(String... args) {
        if (examRepository.findAll().isEmpty()) {
            log.info("Seeding exam data from files...");
            List<Exam> exams = examFileLoader.loadAllExams();
            
            if (exams.isEmpty()) {
                log.warn("No exam files found in classpath:exams/");
                return;
            }
            
            for (Exam exam : exams) {
                examRepository.save(exam);
                log.info("Saved exam: {}", exam.getTitle());
            }
            
            log.info("Exam data seeded successfully ({} exams)", exams.size());
        } else {
            log.info("Exam data already exists, skipping seed");
        }
    }
}
