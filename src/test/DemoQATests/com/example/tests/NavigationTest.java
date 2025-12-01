package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for navigation menu validation.
 * Test Case 5: Validate navigation menu
 */
public class NavigationTest extends BaseTest {

    @Test(description = "Validate navigation menu")
    public void verifyNavigationMenu() {
        // Navigate to home page
        HomePage homePage = new HomePage();

        // Assert that navigation menu is visible
        Assert.assertTrue(homePage.isNavVisible(),
                "Main navigation menu should be visible on the home page");
    }
}

