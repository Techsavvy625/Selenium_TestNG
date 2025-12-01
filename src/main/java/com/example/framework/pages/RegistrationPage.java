package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;

/**
 * Page Object Model for the Registration Page.
 * Contains methods for user registration functionality.
 */
public class RegistrationPage extends BasePage {

    // Locators
    private static final By FIRST_NAME = By.id("input-firstname");
    private static final By LAST_NAME = By.id("input-lastname");
    private static final By EMAIL = By.id("input-email");
    private static final By TELEPHONE = By.id("input-telephone");
    private static final By PASSWORD = By.id("input-password");
    private static final By PASSWORD_CONFIRM = By.id("input-confirm");
    private static final By PRIVACY_CHECKBOX = By.name("agree");
    private static final By CONTINUE_BUTTON = By.cssSelector("input[type='submit'][value='Continue']");
    private static final By ERROR_MESSAGES = By.cssSelector(".text-danger");

    /**
     * Registers a new user account.
     *
     * @param firstName       user first name
     * @param lastName        user last name
     * @param email           user email
     * @param telephone       user phone number
     * @param password        user password
     * @return AccountPage instance after successful registration
     */
    public AccountPage register(String firstName, String lastName, String email, String telephone, String password) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(EMAIL, email);
        type(TELEPHONE, telephone);
        type(PASSWORD, password);
        type(PASSWORD_CONFIRM, password);
        click(PRIVACY_CHECKBOX);
        click(CONTINUE_BUTTON);
        return new AccountPage();
    }

    /**
     * Attempts to submit registration form with empty fields.
     * Used for validation testing.
     *
     * @return RegistrationPage instance (stays on registration page)
     */
    public RegistrationPage submitEmptyForm() {
        click(CONTINUE_BUTTON);
        return this;
    }

    /**
     * Checks if the registration page is loaded.
     *
     * @return true if first name field is displayed, false otherwise
     */
    public boolean isOnRegistrationPage() {
        return isDisplayed(FIRST_NAME);
    }

    /**
     * Checks if error messages are displayed (for form validation).
     *
     * @return true if error messages are present, false otherwise
     */
    public boolean hasErrorMessages() {
        return isDisplayed(ERROR_MESSAGES);
    }

    /**
     * Gets all error messages on the page.
     *
     * @return the error message text
     */
    public String getErrorMessage() {
        if (hasErrorMessages()) {
            return getText(ERROR_MESSAGES);
        }
        return "";
    }
}

