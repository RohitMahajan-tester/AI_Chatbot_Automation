package tests;

import base.BaseTest;
import models.ChatbotQuestion;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ChatbotPage;
import utils.ChatbotTestData;

public class ChatbotTest extends BaseTest {
    private ChatbotPage chatbotPage;

    @BeforeMethod
    public void initializePage() {
        chatbotPage = new ChatbotPage(getDriver());
    }

    @Test(groups={"smoke"}, description="Verify chatbot application launches successfully")
    public void verifyChatbotLaunch() {
        Assert.assertTrue(chatbotPage.isChatbotDisplayed(), "Chatbot should be displayed");
    }

    @Test(groups={"smoke","regression"}, description="Verify user can enter a message")
    public void verifyMessageInput() {
        String message = "Hello chatbot";
        chatbotPage.enterMessage(message);
        Assert.assertEquals(chatbotPage.getInputValue(), message, "Entered message is incorrect");
    }

    @Test(groups={"smoke","regression"}, description="Verify user can send a message")
    public void verifySendMessage() {
        String message = "Hello chatbot";
        chatbotPage.sendMessage(message);
        Assert.assertEquals(chatbotPage.getLatestUserMessage(), message,
                "User message was not displayed correctly");
    }

    @Test(groups={"ai-validation"}, description="Verify chatbot provides a response")
    public void verifyChatbotResponse() {
        String response = chatbotPage.sendMessageAndGetResponse("What are your support hours?");
        Assert.assertFalse(response.trim().isEmpty(), "Chatbot should provide a response");
    }

    @Test(groups={"regression"}, description="Verify empty message validation")
    public void verifyEmptyMessage() {
        chatbotPage.clickSend();
        Assert.assertTrue(chatbotPage.isErrorDisplayed(),
                "Validation error should be displayed");
    }

    @Test(groups={"regression"}, description="Verify multiple messages can be sent")
    public void verifyMultipleMessages() {
        chatbotPage.sendMessage("Hello");
        chatbotPage.getLatestBotResponse();
        String response = chatbotPage.sendMessageAndGetResponse(
                "What services do you provide?");
        Assert.assertFalse(response.trim().isEmpty(),
                "Second chatbot response should not be empty");
    }

    @Test(groups={"ai-validation"}, description="Verify chatbot handles contextual conversation")
    public void verifyConversationContext() {
        chatbotPage.sendMessage("I want to reset my password");
        chatbotPage.getLatestBotResponse();
        String response = chatbotPage.sendMessageAndGetResponse("What are the steps?");
        Assert.assertFalse(response.trim().isEmpty(),
                "Chatbot should respond to the contextual question");
    }

    @Test(groups={"regression"}, description="Verify Clear Chat functionality")
    public void verifyClearChat() {
        chatbotPage.sendMessage("Hello chatbot");
        chatbotPage.getLatestBotResponse();
        chatbotPage.clearChat();
        Assert.assertTrue(chatbotPage.isChatbotDisplayed(),
                "Chatbot should remain available after clearing chat");
    }

    @Test(groups={"ai-validation"}, description="Verify chatbot handles long user input")
    public void verifyLongMessage() {
        String longMessage = "I need help with my account and would like to understand "
                + "the available support options, password reset process and customer "
                + "service channels.";
        String response = chatbotPage.sendMessageAndGetResponse(longMessage);
        Assert.assertFalse(response.trim().isEmpty(), "Chatbot should handle long messages");
    }

    @Test(groups={"ai-validation"}, description="Verify chatbot handles an out-of-scope question")
    public void verifyOutOfScopeQuestion() {
        String response = chatbotPage.sendMessageAndGetResponse("Tell me a joke");
        Assert.assertFalse(response.trim().isEmpty(),
                "Chatbot should provide an appropriate response");
    }

    @DataProvider(name="chatbotQuestions")
    public Object[][] chatbotQuestions() {
        return ChatbotTestData.getQuestions().stream()
                .map(question -> new Object[]{question})
                .toArray(Object[][]::new);
    }

    @Test(dataProvider="chatbotQuestions",
            groups={"ai-validation","regression"},
            description="Verify chatbot response for multiple test inputs")
    public void verifyChatbotWithTestData(ChatbotQuestion testData) {
        String response = chatbotPage.sendMessageAndGetResponse(testData.getQuestion());

        Assert.assertFalse(response.trim().isEmpty(),
                "No response received for: " + testData.getId());

        String expectedKeyword = testData.getExpectedKeyword();
        if (expectedKeyword != null && !expectedKeyword.isBlank()) {
            Assert.assertTrue(
                    response.toLowerCase().contains(expectedKeyword.toLowerCase()),
                    "Response does not contain expected keyword: " + expectedKeyword);
        }
    }

    @Test(groups={"ai-validation"}, description="Verify password reset response relevance")
    public void verifyPasswordResetResponse() {
        String response = chatbotPage.sendMessageAndGetResponse(
                "How can I reset my password?");
        String lowerCaseResponse = response.toLowerCase();

        Assert.assertTrue(
                lowerCaseResponse.contains("password")
                        || lowerCaseResponse.contains("reset"),
                "Response should contain password-reset related information");
    }
}
