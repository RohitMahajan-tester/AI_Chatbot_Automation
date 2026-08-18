package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ChatbotPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Update these if your chatbot HTML uses different IDs/classes.
    private final By messageInput = By.id("messageInput");
    private final By sendButton = By.id("sendButton");
    private final By clearChatButton = By.id("clearChat");
    private final By chatMessages = By.id("chatMessages");
    private final By botMessage = By.cssSelector(".bot-message .message-content");
    private final By userMessage = By.cssSelector(".user-message .message-content");
    private final By errorMessage = By.id("errorMessage");

    public ChatbotPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isChatbotDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chatMessages)).isDisplayed();
    }

    public void enterMessage(String message) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(messageInput));
        input.clear();
        input.sendKeys(message);
    }

    public String getInputValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(messageInput))
                .getAttribute("value");
    }

    public void clickSend() {
        wait.until(ExpectedConditions.elementToBeClickable(sendButton)).click();
    }

    public void sendMessage(String message) {
        enterMessage(message);
        clickSend();
    }

    public String getLatestUserMessage() {
        List<WebElement> messages = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(userMessage));
        return messages.get(messages.size() - 1).getText();
    }

    public int getBotMessageCount() {
        return driver.findElements(botMessage).size();
    }

    public String waitForNewBotResponse(int previousCount) {
        wait.until(driver -> driver.findElements(botMessage).size() > previousCount);
        List<WebElement> responses = driver.findElements(botMessage);
        return responses.get(responses.size() - 1).getText();
    }

    public String sendMessageAndGetResponse(String message) {
        int previousCount = getBotMessageCount();
        enterMessage(message);
        clickSend();
        return waitForNewBotResponse(previousCount);
    }

    public String getLatestBotResponse() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(botMessage));
        List<WebElement> responses = driver.findElements(botMessage);
        return responses.get(responses.size() - 1).getText();
    }

    public void clearChat() {
        wait.until(ExpectedConditions.elementToBeClickable(clearChatButton)).click();
    }

    public boolean isErrorDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).isDisplayed();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }
}
