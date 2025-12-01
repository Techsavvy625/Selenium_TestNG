package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for product search functionality.
 * Test Case 1: Verify user can search for a product
 */
public class SearchTest extends BaseTest {

    @Test(description = "Verify user can search for a product")
    public void verifySearchProduct() {
        // Navigate to home page and search for a product
        HomePage homePage = new HomePage();
        SearchResultsPage searchResultsPage = homePage.searchProduct("MacBook");

        // Assert that the product is listed in search results
        Assert.assertTrue(searchResultsPage.isProductListed("MacBook"),
                "Expected product 'MacBook' should be listed in search results");
        Assert.assertTrue(searchResultsPage.hasResults(),
                "Search results should be displayed");
    }
}

