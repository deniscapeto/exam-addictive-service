package com.examaddictive.infrastructure.repository.dynamodb.configuration;

import com.examaddictive.infrastructure.repository.dynamodb.model.ExamDto;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.services.dynamodb.model.ResourceNotFoundException;

public class DynamoDbSetup {

    public static void setupDatabase(DynamoDbEnhancedClient dynamoDbClient) {
        createTableIfNotExists(dynamoDbClient, ExamDto.TABLE_NAME, ExamDto.class);
    }

    public static void createTableIfNotExists(DynamoDbEnhancedClient dynamoDbClient, String tableName, Class<?> clazz) {
        var table = dynamoDbClient.table(tableName, TableSchema.fromBean(clazz));
        try {
            table.describeTable();
        } catch (ResourceNotFoundException e) {
            table.createTable();
        }
    }
}
