package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import models.ChatbotQuestion;

import java.io.InputStream;
import java.util.List;

public final class ChatbotTestData {
    private ChatbotTestData() {}

    public static List<ChatbotQuestion> getQuestions() {
        try (InputStream input = ChatbotTestData.class.getClassLoader()
                .getResourceAsStream("chatbot-test-data.json")) {
            if (input == null) throw new IllegalStateException("chatbot-test-data.json not found");

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(input);

            return mapper.convertValue(
                    root.get("questions"),
                    new TypeReference<List<ChatbotQuestion>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Unable to load chatbot test data", e);
        }
    }
}
