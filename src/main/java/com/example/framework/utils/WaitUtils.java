package com.example.framework.utils;

import com.example.framework.config.ConfigManager;
import com.example.framework.drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Utility class for explicit waits in Selenium tests.
 * Provides reusable wait methods for common element conditions.
 */
public final class WaitUtils {

    private WaitUtils() {
    }

    private static WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    private static WebDriverWait getWait() {
        long timeout = ConfigManager.getInt("explicit.wait", 15);
        return new WebDriverWait(getDriver(), Duration.ofSeconds(timeout));
    }

    /**
     * Waits for an element to be visible on the page.
     *
     * @param locator the By locator of the element
     * @return the visible WebElement
     */
    public static WebElement waitForVisible(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits for an element to be clickable.
     *
     * @param locator the By locator of the element
     * @return the clickable WebElement
     */
    public static WebElement waitForClickable(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Waits for an element to be present in the DOM.
     *
     * @param locator the By locator of the element
     * @return the WebElement
     */
    public static WebElement waitForPresent(By locator) {
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }
}

