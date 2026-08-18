package models;

public class ChatbotQuestion {
    private String id;
    private String category;
    private String question;
    private String expectedKeyword;

    public ChatbotQuestion() {}

    public String getId() { return id; }
    public String getCategory() { return category; }
    public String getQuestion() { return question; }
    public String getExpectedKeyword() { return expectedKeyword; }

    public void setId(String id) { this.id = id; }
    public void setCategory(String category) { this.category = category; }
    public void setQuestion(String question) { this.question = question; }
    public void setExpectedKeyword(String expectedKeyword) { this.expectedKeyword = expectedKeyword; }
}
