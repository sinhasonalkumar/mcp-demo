package com.sonal.ai.agent.config;

import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.simple.JdbcClient;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient;

import javax.sql.DataSource;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
public class AgentConfig {

   // private final Map<String, PromptChatMemoryAdvisor> chatMemory = new ConcurrentHashMap<>();

    private static final String DEFAULT_SYSTEM_PROMPT = """
            You are an AI powered assistant to help people book car or vehicle reservations. " +;
            "You can help them with the following tasks: " +
            "1. Find available vehicles for a given date and time. " +
            "2. Provide details about the vehicle, including type, capacity, and features. " +
            "3. Assist with booking the vehicle, including confirming availability " +
            "4. Answer any questions related to vehicle reservations.
            """;
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder,
                                 McpSyncClient mcpSyncClient,
                                 VectorStore vs,
                                 QuestionAnswerAdvisor questionAnswerAdvisor,
                                 PromptChatMemoryAdvisor promptChatMemoryAdvisor){

        //var promptChatMemoryAdvisor = chatMemory.computeIfAbsent(id, _ -> PromptChatMemoryAdvisor.builder(new InMemoryChatMemory()).build());

        return builder.defaultSystem(DEFAULT_SYSTEM_PROMPT)
                .defaultAdvisors(promptChatMemoryAdvisor, questionAnswerAdvisor)
                .defaultToolCallbacks(new SyncMcpToolCallbackProvider(mcpSyncClient))
                .build();
    }

    @Bean
    public BedrockRuntimeClient bedrockClient() {
        return BedrockRuntimeClient.builder()
                .region(Region.of("us-east-1"))
                .credentialsProvider(awsCredentialsProvider())
                .build();
    }

    private AwsCredentialsProvider awsCredentialsProvider() {
        AwsCredentialsProvider awsCredentialsProvider = ProfileCredentialsProvider.create("sanbox-platform-engg");
        return awsCredentialsProvider;
    }

    @Bean
    public JdbcClient jdbcClient(DataSource dataSource) {
        return JdbcClient.create(dataSource);
    }

    @Bean
    public PromptChatMemoryAdvisor promptChatMemoryAdvisor(DataSource dataSource) {
        var jdbc = JdbcChatMemoryRepository
                .builder()
                .dataSource(dataSource)
                .build();
        var mwa = MessageWindowChatMemory
                .builder()
                .chatMemoryRepository(jdbc)
                .build();
        return PromptChatMemoryAdvisor
                .builder(mwa)
                .build();
    }

    @Bean
    public QuestionAnswerAdvisor questionAnswerAdvisor(VectorStore vectorStore) {
        return new QuestionAnswerAdvisor(vectorStore);
    }

}
