package com.example.framework.listeners;

import com.example.framework.config.ConfigManager;
import com.example.framework.drivers.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.util.Strings;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestListener implements ITestListener {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    @Override
    public void onStart(ITestContext context) {
        Reporter.log("Starting suite: " + context.getName(), true);
    }

    @Override
    public void onFinish(ITestContext context) {
        Reporter.log("Finished suite: " + context.getName(), true);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Reporter.log("Test failed: " + result.getName(), true);
        if (ConfigManager.getBoolean("screenshots.on.failure", true)) {
            captureScreenshot(result.getName());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Reporter.log("Test passed: " + result.getName(), true);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Reporter.log("Test skipped: " + result.getName(), true);
    }

    private void captureScreenshot(String testName) {
        WebDriver driver = DriverManager.getDriver();
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return;
        }

        byte[] screenshot = screenshotDriver.getScreenshotAs(OutputType.BYTES);
        Path screenshotDir = Paths.get("reports", "screenshots");
        try {
            Files.createDirectories(screenshotDir);
            String sanitized = Strings.isNullOrEmpty(testName) ? "test" : testName.replaceAll("\\s+", "_");
            Path screenshotPath = screenshotDir.resolve(sanitized + "_" + FORMATTER.format(LocalDateTime.now()) + ".png");
            Files.write(screenshotPath, screenshot);
            Reporter.log("Saved screenshot to: " + screenshotPath, true);
        } catch (IOException e) {
            Reporter.log("Unable to save screenshot: " + e.getMessage(), true);
        }
    }
}

