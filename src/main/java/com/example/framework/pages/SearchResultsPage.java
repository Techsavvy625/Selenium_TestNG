package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Model for the Search Results Page.
 * Contains methods for interacting with search results.
 */
public class SearchResultsPage extends BasePage {

    // Locators
    private static final By PRODUCT_TITLES = By.cssSelector(".product-layout .caption a");
    private static final By SORT_DROPDOWN = By.id("input-sort");
    private static final By PRODUCT_LAYOUT = By.cssSelector(".product-layout");

    /**
     * Checks if a product is listed in the search results.
     *
     * @param expected the expected product name
     * @return true if product is found, false otherwise
     */
    public boolean isProductListed(String expected) {
        List<WebElement> products = findElements(PRODUCT_TITLES);
        for (WebElement product : products) {
            if (product.getText().toLowerCase().contains(expected.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Opens a product page by clicking on the product link.
     *
     * @param productName the name of the product to open
     * @return ProductPage instance
     */
    public ProductPage openProduct(String productName) {
        // Find product by link text containing the product name
        By productLink = By.xpath("//a[contains(text(),'" + productName + "')]");
        click(productLink);
        return new ProductPage();
    }

    /**
     * Sorts products by the specified option.
     *
     * @param sortOption the sort option (e.g., "Price (High > Low)")
     * @return SearchResultsPage instance for method chaining
     */
    public SearchResultsPage sortBy(String sortOption) {
        selectByText(SORT_DROPDOWN, sortOption);
        return this;
    }

    /**
     * Checks if search results are displayed.
     *
     * @return true if products are displayed, false otherwise
     */
    public boolean hasResults() {
        return isDisplayed(PRODUCT_LAYOUT);
    }
}

