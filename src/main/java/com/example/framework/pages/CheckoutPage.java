package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;

/**
 * Page Object Model for the Checkout Page.
 * Contains methods for guest checkout and filling checkout details.
 */
public class CheckoutPage extends BasePage {

    // Locators
    private static final By GUEST_CHECKOUT_RADIO = By.cssSelector("input[value='guest']");
    private static final By CONTINUE_BUTTON = By.id("button-account");
    private static final By FIRST_NAME = By.id("input-payment-firstname");
    private static final By LAST_NAME = By.id("input-payment-lastname");
    private static final By EMAIL = By.id("input-payment-email");
    private static final By TELEPHONE = By.id("input-payment-telephone");
    private static final By ADDRESS_1 = By.id("input-payment-address-1");
    private static final By CITY = By.id("input-payment-city");
    private static final By POSTCODE = By.id("input-payment-postcode");
    private static final By COUNTRY = By.id("input-payment-country");
    private static final By REGION = By.id("input-payment-zone");
    private static final By CONTINUE_PAYMENT_BUTTON = By.id("button-payment-address");
    private static final By CONTINUE_SHIPPING_BUTTON = By.id("button-shipping-address");
    private static final By CONTINUE_SHIPPING_METHOD_BUTTON = By.id("button-shipping-method");
    private static final By TERMS_CHECKBOX = By.name("agree");
    private static final By CONTINUE_PAYMENT_METHOD_BUTTON = By.id("button-payment-method");
    private static final By CONFIRM_ORDER_BUTTON = By.id("button-confirm");

    /**
     * Selects guest checkout option.
     *
     * @return CheckoutPage instance for method chaining
     */
    public CheckoutPage selectGuestCheckout() {
        if (isDisplayed(GUEST_CHECKOUT_RADIO)) {
            click(GUEST_CHECKOUT_RADIO);
        }
        click(CONTINUE_BUTTON);
        return this;
    }

    /**
     * Fills guest checkout details.
     *
     * @param firstName first name
     * @param lastName  last name
     * @param email     email address
     * @param telephone phone number
     * @param address   street address
     * @param city      city name
     * @param postcode  postal code
     * @return CheckoutPage instance for method chaining
     */
    public CheckoutPage fillGuestDetails(String firstName, String lastName, String email,
                                         String telephone, String address, String city, String postcode) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(EMAIL, email);
        type(TELEPHONE, telephone);
        type(ADDRESS_1, address);
        type(CITY, city);
        type(POSTCODE, postcode);
        
        // Select country and region if dropdowns are present
        if (isDisplayed(COUNTRY)) {
            selectByValue(COUNTRY, "99"); // Default to a country value
        }
        if (isDisplayed(REGION)) {
            selectByValue(REGION, "1503"); // Default to a region value
        }
        
        click(CONTINUE_PAYMENT_BUTTON);
        return this;
    }

    /**
     * Continues with shipping address (uses billing address).
     *
     * @return CheckoutPage instance for method chaining
     */
    public CheckoutPage continueShippingAddress() {
        if (isDisplayed(CONTINUE_SHIPPING_BUTTON)) {
            click(CONTINUE_SHIPPING_BUTTON);
        }
        return this;
    }

    /**
     * Continues with shipping method.
     *
     * @return CheckoutPage instance for method chaining
     */
    public CheckoutPage continueShippingMethod() {
        if (isDisplayed(CONTINUE_SHIPPING_METHOD_BUTTON)) {
            click(CONTINUE_SHIPPING_METHOD_BUTTON);
        }
        return this;
    }

    /**
     * Accepts terms and continues with payment method.
     *
     * @return CheckoutPage instance for method chaining
     */
    public CheckoutPage acceptTermsAndContinue() {
        if (isDisplayed(TERMS_CHECKBOX)) {
            click(TERMS_CHECKBOX);
        }
        if (isDisplayed(CONTINUE_PAYMENT_METHOD_BUTTON)) {
            click(CONTINUE_PAYMENT_METHOD_BUTTON);
        }
        return this;
    }

    /**
     * Confirms the order.
     *
     * @return CheckoutPage instance
     */
    public CheckoutPage confirmOrder() {
        if (isDisplayed(CONFIRM_ORDER_BUTTON)) {
            click(CONFIRM_ORDER_BUTTON);
        }
        return this;
    }
}

