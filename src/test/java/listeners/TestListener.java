package listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {
    private static final ThreadLocal<ExtentTest> EXTENT_TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        ExtentTest test = ExtentManager.getInstance().createTest(
                description == null ? result.getName() : description);
        EXTENT_TEST.set(test);
        test.log(Status.INFO, "Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        EXTENT_TEST.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        EXTENT_TEST.get().fail("Test Failed");
        if (result.getThrowable() != null) {
            EXTENT_TEST.get().fail(result.getThrowable());
        }

        Object instance = result.getInstance();
        if (instance instanceof base.BaseTest baseTest) {
            String screenshot = ScreenshotUtil.captureScreenshot(
                    baseTest.getDriver(), result.getName());
            if (screenshot != null) {
                EXTENT_TEST.get().addScreenCaptureFromPath(screenshot);
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        EXTENT_TEST.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
        EXTENT_TEST.remove();
    }
}
