package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for UI error validation on empty forms.
 * Test Case 10: UI error validation for an empty form
 */
public class EmptyFormValidationTest extends BaseTest {

    @Test(description = "UI error validation for an empty form")
    public void registrationEmptyFormShowsErrors() {
        // Navigate to home page and go to registration page
        HomePage homePage = new HomePage();
        RegistrationPage registrationPage = homePage.goToRegister();

        // Verify registration page is loaded
        Assert.assertTrue(registrationPage.isOnRegistrationPage(),
                "Registration page should be loaded");

        // Submit form directly without filling any fields
        registrationPage.submitEmptyForm();

        // Assert that error messages are displayed for empty form validation
        // The site should show validation errors for required fields
        Assert.assertTrue(registrationPage.hasErrorMessages(),
                "Form validation errors should be displayed when submitting empty form");

        // Verify error message is not empty
        String errorMessage = registrationPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(),
                "Error message should not be empty for empty form submission");
    }
}

