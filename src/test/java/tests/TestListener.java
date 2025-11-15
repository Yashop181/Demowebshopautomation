package tests;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import utils.ReportUtil;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).getDriver();  // Correct driver access

        String testName = result.getName();

        ScreenshotUtil.takeScreenshot(driver, testName);

        System.out.println("Screenshot captured for failed test: " + testName);

        // Log failure in report
        ReportUtil.log("❌ Test Failed: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ReportUtil.log("✅ Test Passed: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ReportUtil.saveReport();  // Save report at the end of all tests
    }
}
