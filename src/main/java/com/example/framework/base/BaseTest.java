package com.example.framework.base;

import com.example.framework.config.ConfigManager;
import com.example.framework.drivers.DriverFactory;
import com.example.framework.drivers.DriverManager;
import com.example.framework.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

/**
 * Base test class that all test classes should extend.
 * Provides setup and teardown methods for WebDriver initialization and cleanup.
 */
public abstract class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        // Configuration loaded in static block of ConfigManager
    }

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        WebDriver driver = DriverFactory.createInstance(browser);
        DriverManager.setDriver(driver);
        driver.get(ConfigManager.get("base.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Take screenshot on failure if enabled
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.attachIfFailed();
        }
        DriverManager.unload();
    }
}

