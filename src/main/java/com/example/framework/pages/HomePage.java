package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;

/**
 * Page Object Model for the OpenCart Home Page.
 * Contains all locators and methods for interacting with the home page.
 */
public class HomePage extends BasePage {

    // Locators
    private static final By SEARCH_BOX = By.name("search");
    private static final By SEARCH_BUTTON = By.cssSelector("div#search button");
    private static final By MY_ACCOUNT_MENU = By.cssSelector("a[title='My Account']");
    private static final By LOGIN_LINK = By.linkText("Login");
    private static final By REGISTER_LINK = By.linkText("Register");
    private static final By CART_BUTTON = By.id("cart");
    private static final By NAV_MENU = By.cssSelector("#menu .navbar-nav");

    /**
     * Searches for a product using the search box.
     *
     * @param product the product name to search for
     * @return SearchResultsPage instance
     */
    public SearchResultsPage searchProduct(String product) {
        type(SEARCH_BOX, product);
        click(SEARCH_BUTTON);
        return new SearchResultsPage();
    }

    /**
     * Navigates to the login page.
     *
     * @return LoginPage instance
     */
    public LoginPage goToLogin() {
        click(MY_ACCOUNT_MENU);
        click(LOGIN_LINK);
        return new LoginPage();
    }

    /**
     * Navigates to the registration page.
     *
     * @return RegistrationPage instance
     */
    public RegistrationPage goToRegister() {
        click(MY_ACCOUNT_MENU);
        click(REGISTER_LINK);
        return new RegistrationPage();
    }

    /**
     * Opens the shopping cart.
     *
     * @return CartPage instance
     */
    public CartPage openCart() {
        click(CART_BUTTON);
        return new CartPage();
    }

    /**
     * Verifies if the navigation menu is visible.
     *
     * @return true if navigation menu is displayed, false otherwise
     */
    public boolean isNavVisible() {
        return isDisplayed(NAV_MENU);
    }
}

