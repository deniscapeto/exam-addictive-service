package com.examaddictive.infrastructure.repository.dynamodb;

import com.examaddictive.domain.model.Exam;
import com.examaddictive.domain.repository.ExamRepository;
import com.examaddictive.infrastructure.repository.dynamodb.adapter.ExamMapper;
import com.examaddictive.infrastructure.repository.dynamodb.model.ExamDto;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Repository
@RequiredArgsConstructor
@Slf4j
@ConditionalOnProperty(name = "examaddictive.repository.dynamodb.enabled", havingValue = "true")
public class ExamRepositoryDynamoDb implements ExamRepository {

    private final DynamoDbEnhancedClient dynamoDbEnhancedClient;

    private DynamoDbTable<ExamDto> getTable() {
        return dynamoDbEnhancedClient.table(ExamDto.TABLE_NAME, TableSchema.fromBean(ExamDto.class));
    }

    @Override
    public List<Exam> findByTags(List<String> tags) {
        // Scan all items and filter by tags (OR logic - any matching tag)
        // Note: For production with large datasets, consider using GSI on tags
        List<ExamDto> allExams = new ArrayList<>();
        getTable().scan().items().forEach(allExams::add);

        return allExams.stream()
                .filter(examDto -> examDto.getTags() != null &&
                        examDto.getTags().stream().anyMatch(tags::contains))
                .map(ExamMapper.INSTANCE::toDomain)
                .toList();
    }

    @Override
    public Optional<Exam> findById(String id) {
        Key key = Key.builder().partitionValue(id).build();
        ExamDto examDto = getTable().getItem(key);
        return Optional.ofNullable(examDto).map(ExamMapper.INSTANCE::toDomain);
    }

    @Override
    public Exam save(Exam exam) {
        ExamDto dto = ExamMapper.INSTANCE.toDto(exam);
        if (dto.getId() == null) {
            dto.setId(UUID.randomUUID().toString());
        }
        try {
            getTable().putItem(dto);
            return ExamMapper.INSTANCE.toDomain(dto);
        } catch (Exception e) {
            log.error("Error saving exam with id: {}", dto.getId(), e);
            throw e;
        }
    }

    @Override
    public List<Exam> findAll() {
        List<ExamDto> allExams = new ArrayList<>();
        getTable().scan().items().forEach(allExams::add);
        return allExams.stream()
                .map(ExamMapper.INSTANCE::toDomain)
                .toList();
    }
}
