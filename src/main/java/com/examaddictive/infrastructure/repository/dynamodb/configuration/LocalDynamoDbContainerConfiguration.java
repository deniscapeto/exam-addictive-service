package com.examaddictive.infrastructure.repository.dynamodb.configuration;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.util.List;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.utility.DockerImageName;

@Configuration
@Profile({"local", "test", "default"})
public class LocalDynamoDbContainerConfiguration {

    public static final GenericContainer<?> sharedDynamoDb =
            new GenericContainer<>(DockerImageName.parse("amazon/dynamodb-local:latest"))
                    .withReuse(true)
                    .withExposedPorts(8000)
                    .withCommand("-jar", "DynamoDBLocal.jar", "-sharedDb", "-inMemory")
                    .waitingFor(Wait.forListeningPort());

    @PostConstruct
    public void startContainer() {
        sharedDynamoDb.setPortBindings(List.of("8000:8000"));
        sharedDynamoDb.start();
    }

    @PreDestroy
    public void stopContainer() {
        sharedDynamoDb.stop();
    }
}
