package com.examaddictive.infrastructure.loader;

import com.examaddictive.domain.model.Exam;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ExamFileLoader {

    private static final String EXAMS_LOCATION_PATTERN = "classpath:exams/*.yaml";
    
    private final ObjectMapper yamlMapper;
    private final PathMatchingResourcePatternResolver resourceResolver;

    public ExamFileLoader() {
        this.yamlMapper = new ObjectMapper(new YAMLFactory());
        this.resourceResolver = new PathMatchingResourcePatternResolver();
    }

    /**
     * Loads all exam files from the classpath exams folder.
     * Each .yaml file in the folder represents one exam.
     *
     * @return List of Exam objects parsed from YAML files
     */
    public List<Exam> loadAllExams() {
        List<Exam> exams = new ArrayList<>();
        
        try {
            Resource[] resources = resourceResolver.getResources(EXAMS_LOCATION_PATTERN);
            log.info("Found {} exam file(s) to load", resources.length);
            
            for (Resource resource : resources) {
                try {
                    Exam exam = loadExamFromResource(resource);
                    exams.add(exam);
                    log.info("Loaded exam: {} ({} questions)", exam.getTitle(), exam.getQuestionCount());
                } catch (IOException e) {
                    log.error("Failed to load exam from file: {}", resource.getFilename(), e);
                }
            }
        } catch (IOException e) {
            log.error("Failed to scan for exam files", e);
        }
        
        return exams;
    }

    /**
     * Loads a single exam from a Resource.
     *
     * @param resource The resource containing the YAML exam definition
     * @return The parsed Exam object
     * @throws IOException if the file cannot be read or parsed
     */
    private Exam loadExamFromResource(Resource resource) throws IOException {
        log.debug("Loading exam from: {}", resource.getFilename());
        return yamlMapper.readValue(resource.getInputStream(), Exam.class);
    }
}
