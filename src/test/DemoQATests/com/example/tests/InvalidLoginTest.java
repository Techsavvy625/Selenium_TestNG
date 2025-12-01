package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for invalid login credentials validation.
 * Test Case 6: Login with invalid credentials
 */
public class InvalidLoginTest extends BaseTest {

    @Test(description = "Login with invalid credentials")
    public void loginWithInvalidCredentials() {
        // Navigate to home page and go to login page
        HomePage homePage = new HomePage();
        LoginPage loginPage = homePage.goToLogin();

        // Verify login page is loaded
        Assert.assertTrue(loginPage.isLoginPageLoaded(),
                "Login page should be loaded");

        // Attempt login with invalid credentials
        loginPage.loginInvalid("wrong@example.com", "badpassword123");

        // Assert that warning message is displayed
        Assert.assertTrue(loginPage.isWarningDisplayed(),
                "Warning message should be displayed for invalid credentials");

        // Verify warning message contains expected text
        String warningMessage = loginPage.getWarningMessage();
        Assert.assertFalse(warningMessage.isEmpty(),
                "Warning message should not be empty");
    }
}

