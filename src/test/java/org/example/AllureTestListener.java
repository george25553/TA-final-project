package org.example;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class AllureTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            AllureAttachmentUtils.takeScreenshot(driver, "Failed: " + result.getName());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            AllureAttachmentUtils.takeScreenshot(driver, "Skipped: " + result.getName());
        }
    }
}
