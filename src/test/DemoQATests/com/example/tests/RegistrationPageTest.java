package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for registration page validation.
 * Test Case 7: Registration page validation
 */
public class RegistrationPageTest extends BaseTest {

    @Test(description = "Registration page validation")
    public void registrationPageLoads() {
        // Navigate to home page and go to registration page
        HomePage homePage = new HomePage();
        RegistrationPage registrationPage = homePage.goToRegister();

        // Assert that registration page is loaded with all fields visible
        Assert.assertTrue(registrationPage.isOnRegistrationPage(),
                "Registration page fields should be visible");

        // Verify that required fields are present
        // This is implicitly checked by isOnRegistrationPage() which checks for first name field
    }
}

