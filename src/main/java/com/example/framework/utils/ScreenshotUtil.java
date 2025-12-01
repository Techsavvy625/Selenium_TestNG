package com.example.framework.utils;

import com.example.framework.drivers.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for taking screenshots during test execution.
 */
public final class ScreenshotUtil {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtil() {
    }

    /**
     * Takes a screenshot and saves it to the target/screenshots directory.
     *
     * @param name the name for the screenshot file
     */
    public static void takeScreenshot(String name) {
        WebDriver driver = DriverManager.getDriver();
        if (!(driver instanceof TakesScreenshot)) {
            LoggerUtil.error("Driver does not support screenshots");
            return;
        }

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path screenshotsDir = Paths.get("target", "screenshots");
            Files.createDirectories(screenshotsDir);
            String dest = screenshotsDir.resolve(name + ".png").toString();
            Files.copy(src.toPath(), Paths.get(dest));
            LoggerUtil.info("Screenshot saved: " + dest);
        } catch (IOException e) {
            LoggerUtil.error("Failed to save screenshot: " + e.getMessage());
        }
    }

    /**
     * Takes a screenshot with timestamp appended to the name.
     *
     * @param name the base name for the screenshot file
     */
    public static void takeScreenshotWithTimestamp(String name) {
        String timestamp = FORMATTER.format(LocalDateTime.now());
        takeScreenshot(name + "_" + timestamp);
    }

    /**
     * Placeholder method for attaching screenshots on test failure.
     * Actual integration should be done via TestNG listener.
     */
    public static void attachIfFailed() {
        // This method is called from BaseTest tearDown
        // Actual screenshot capture is handled by TestListener
    }
}

