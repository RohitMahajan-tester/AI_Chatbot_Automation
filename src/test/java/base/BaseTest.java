package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.DriverManager;
import utils.WebDriverFactory;

import java.time.Duration;

public class BaseTest {
    protected WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriver driver = WebDriverFactory.createDriver(
                ConfigReader.getProperty("browser"));
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(
                Long.parseLong(ConfigReader.getProperty("timeout"))));
        driver.get(ConfigReader.getProperty("baseUrl"));
    }

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
