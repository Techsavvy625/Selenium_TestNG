package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;

/**
 * Page Object Model for the Product Details Page.
 * Contains methods for interacting with product details and adding to cart.
 */
public class ProductPage extends BasePage {

    // Locators
    private static final By ADD_TO_CART_BUTTON = By.id("button-cart");
    private static final By PRODUCT_NAME = By.cssSelector("h1");
    private static final By PRODUCT_PRICE = By.cssSelector(".price");
    private static final By SUCCESS_ALERT = By.cssSelector(".alert-success");

    /**
     * Gets the product name from the product page.
     *
     * @return the product name
     */
    public String getProductName() {
        return getText(PRODUCT_NAME);
    }

    /**
     * Gets the product price.
     *
     * @return the product price text
     */
    public String getProductPrice() {
        return getText(PRODUCT_PRICE);
    }

    /**
     * Adds the product to the shopping cart.
     *
     * @return CartPage instance
     */
    public CartPage addToCart() {
        click(ADD_TO_CART_BUTTON);
        // Wait for success message if present
        try {
            waitForVisibility(SUCCESS_ALERT);
        } catch (Exception e) {
            // Alert may not always appear, continue
        }
        return new CartPage();
    }

    /**
     * Verifies if the product page is loaded correctly.
     *
     * @return true if product name is displayed, false otherwise
     */
    public boolean isProductPageLoaded() {
        return isDisplayed(PRODUCT_NAME);
    }
}

