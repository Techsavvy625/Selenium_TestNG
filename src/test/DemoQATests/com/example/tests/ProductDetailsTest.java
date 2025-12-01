package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.ProductPage;
import com.example.framework.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for product details page validation.
 * Test Case 8: Product details page loads correctly
 */
public class ProductDetailsTest extends BaseTest {

    @Test(description = "Product details page loads correctly")
    public void productDetailsLoad() {
        // Navigate to home page and search for a product
        HomePage homePage = new HomePage();
        SearchResultsPage searchResultsPage = homePage.searchProduct("MacBook");

        // Verify search results are displayed
        Assert.assertTrue(searchResultsPage.hasResults(),
                "Search results should be displayed");

        // Open product page
        ProductPage productPage = searchResultsPage.openProduct("MacBook");

        // Assert that product page is loaded
        Assert.assertTrue(productPage.isProductPageLoaded(),
                "Product page should be loaded");

        // Verify product name is displayed and contains expected text
        String productName = productPage.getProductName();
        Assert.assertFalse(productName.isEmpty(),
                "Product name should be displayed");
        Assert.assertTrue(productName.toLowerCase().contains("macbook"),
                "Product page should display product name containing 'MacBook'");
    }
}

