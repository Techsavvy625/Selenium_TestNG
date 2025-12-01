package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;

/**
 * Page Object Model for the Account Page.
 * Contains methods for verifying account page after login/registration.
 */
public class AccountPage extends BasePage {

    // Locators
    private static final By ACCOUNT_HEADING = By.cssSelector("#content h2");
    private static final By MY_ACCOUNT_MENU = By.cssSelector("a[title='My Account']");
    private static final By LOGOUT_LINK = By.linkText("Logout");
    private static final By SUCCESS_MESSAGE = By.cssSelector(".alert-success");

    /**
     * Verifies if user is logged in by checking account heading.
     *
     * @return true if account heading is displayed, false otherwise
     */
    public boolean isLoggedIn() {
        return isDisplayed(ACCOUNT_HEADING) || isDisplayed(SUCCESS_MESSAGE);
    }

    /**
     * Logs out the user.
     *
     * @return HomePage instance after logout
     */
    public HomePage logout() {
        click(MY_ACCOUNT_MENU);
        click(LOGOUT_LINK);
        return new HomePage();
    }

    /**
     * Gets the account page heading text.
     *
     * @return the heading text
     */
    public String getAccountHeading() {
        if (isDisplayed(ACCOUNT_HEADING)) {
            return getText(ACCOUNT_HEADING);
        }
        return "";
    }
}

