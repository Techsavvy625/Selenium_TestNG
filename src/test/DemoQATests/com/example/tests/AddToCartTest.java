package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.CartPage;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.ProductPage;
import com.example.framework.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for adding items to cart functionality.
 * Test Case 2: Add item to cart
 */
public class AddToCartTest extends BaseTest {

    @Test(description = "Add item to cart")
    public void addProductToCart() {
        // Navigate to home page and search for a product
        HomePage homePage = new HomePage();
        SearchResultsPage searchResultsPage = homePage.searchProduct("iPhone");

        // Open product page
        ProductPage productPage = searchResultsPage.openProduct("iPhone");

        // Verify product page is loaded
        Assert.assertTrue(productPage.isProductPageLoaded(),
                "Product page should be loaded");

        // Add product to cart
        CartPage cartPage = productPage.addToCart();

        // Assert that cart is displayed after adding item
        Assert.assertTrue(cartPage.isCartDisplayed(),
                "Cart should be displayed after adding an item");
    }
}

