package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;

/**
 * Page Object Model for the Login Page.
 * Contains methods for user login functionality.
 */
public class LoginPage extends BasePage {

    // Locators
    private static final By EMAIL_INPUT = By.id("input-email");
    private static final By PASSWORD_INPUT = By.id("input-password");
    private static final By LOGIN_BUTTON = By.cssSelector("input[value='Login']");
    private static final By WARNING_MESSAGE = By.cssSelector(".alert.alert-danger");

    /**
     * Performs login with valid credentials.
     *
     * @param email    user email
     * @param password user password
     * @return AccountPage instance after successful login
     */
    public AccountPage loginValid(String email, String password) {
        type(EMAIL_INPUT, email);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
        return new AccountPage();
    }

    /**
     * Attempts login with invalid credentials.
     *
     * @param email    user email
     * @param password user password
     * @return LoginPage instance (stays on login page)
     */
    public LoginPage loginInvalid(String email, String password) {
        type(EMAIL_INPUT, email);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
        return this;
    }

    /**
     * Checks if warning message is displayed (for invalid login).
     *
     * @return true if warning is displayed, false otherwise
     */
    public boolean isWarningDisplayed() {
        return isDisplayed(WARNING_MESSAGE);
    }

    /**
     * Gets the warning message text.
     *
     * @return the warning message text
     */
    public String getWarningMessage() {
        if (isWarningDisplayed()) {
            return getText(WARNING_MESSAGE);
        }
        return "";
    }

    /**
     * Verifies if the login page is loaded.
     *
     * @return true if email input is displayed, false otherwise
     */
    public boolean isLoginPageLoaded() {
        return isDisplayed(EMAIL_INPUT);
    }
}
