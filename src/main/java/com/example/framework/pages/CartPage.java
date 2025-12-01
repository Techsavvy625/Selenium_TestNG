package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;

/**
 * Page Object Model for the Shopping Cart Page.
 * Contains methods for managing cart items and proceeding to checkout.
 */
public class CartPage extends BasePage {

    // Locators
    private static final By CART_TABLE = By.cssSelector(".table.table-bordered");
    private static final By REMOVE_BUTTONS = By.cssSelector("button[data-original-title='Remove'], button[title='Remove']");
    private static final By CHECKOUT_BUTTON = By.linkText("Checkout");
    private static final By EMPTY_CART_MESSAGE = By.cssSelector("#content p");
    private static final By CART_ITEMS = By.cssSelector(".table tbody tr");

    /**
     * Checks if the cart is displayed.
     *
     * @return true if cart table is displayed, false otherwise
     */
    public boolean isCartDisplayed() {
        return isDisplayed(CART_TABLE) || isDisplayed(EMPTY_CART_MESSAGE);
    }

    /**
     * Removes the first item from the cart.
     *
     * @return CartPage instance for method chaining
     */
    public CartPage removeFirstItem() {
        if (isDisplayed(REMOVE_BUTTONS)) {
            click(REMOVE_BUTTONS);
        }
        return this;
    }

    /**
     * Proceeds to checkout.
     *
     * @return CheckoutPage instance
     */
    public CheckoutPage proceedToCheckout() {
        click(CHECKOUT_BUTTON);
        return new CheckoutPage();
    }

    /**
     * Checks if the cart is empty.
     *
     * @return true if cart is empty, false otherwise
     */
    public boolean isCartEmpty() {
        return isDisplayed(EMPTY_CART_MESSAGE);
    }

    /**
     * Gets the number of items in the cart.
     *
     * @return the number of cart items
     */
    public int getCartItemCount() {
        return findElements(CART_ITEMS).size();
    }
}

