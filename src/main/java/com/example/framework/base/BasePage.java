package com.example.framework.base;

import com.example.framework.drivers.DriverManager;
import com.example.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final JavascriptExecutor js;
    protected final Actions actions;
    private final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebDriver driver() {
        return driver;
    }

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Clicks on an element after waiting for it to be visible and clickable.
     *
     * @param locator the By locator of the element to click
     */
    protected void click(By locator) {
        WaitUtils.waitForClickable(locator).click();
    }

    /**
     * Types text into an input field after clearing it.
     *
     * @param locator the By locator of the input field
     * @param text    the text to type
     */
    protected void type(By locator, String text) {
        WebElement element = WaitUtils.waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Gets the text content of an element.
     *
     * @param locator the By locator of the element
     * @return the text content
     */
    protected String getText(By locator) {
        return WaitUtils.waitForVisible(locator).getText();
    }

    /**
     * Checks if an element is displayed on the page.
     *
     * @param locator the By locator of the element
     * @return true if element is displayed, false otherwise
     */
    protected boolean isDisplayed(By locator) {
        try {
            return WaitUtils.waitForVisible(locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Performs a JavaScript click on an element.
     *
     * @param locator the By locator of the element to click
     */
    protected void jsClick(By locator) {
        WebElement element = WaitUtils.waitForVisible(locator);
        js.executeScript("arguments[0].click();", element);
    }

    /**
     * Selects an option from a dropdown by visible text.
     *
     * @param locator the By locator of the select element
     * @param text    the visible text of the option to select
     */
    protected void selectByText(By locator, String text) {
        WebElement element = WaitUtils.waitForVisible(locator);
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    /**
     * Selects an option from a dropdown by value.
     *
     * @param locator the By locator of the select element
     * @param value   the value of the option to select
     */
    protected void selectByValue(By locator, String value) {
        WebElement element = WaitUtils.waitForVisible(locator);
        Select select = new Select(element);
        select.selectByValue(value);
    }

    /**
     * Gets all elements matching a locator.
     *
     * @param locator the By locator
     * @return list of WebElements
     */
    protected List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    /**
     * Gets the page title.
     *
     * @return the page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Gets the current URL.
     *
     * @return the current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

