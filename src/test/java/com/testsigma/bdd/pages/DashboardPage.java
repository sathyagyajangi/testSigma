package com.testsigma.bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class DashboardPage extends BasePage {

    // ---- Locators ----
    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    private static final By PRODUCT_PRICES = By.className("inventory_item_price");
    private static final By PRODUCT_NAMES  = By.className("inventory_item_name");

    // ---- Constructor ----
    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // ---- Page Actions ----

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public boolean areProductsDisplayed() {
        return !productItems.isEmpty();
    }

    public int getProductCount() {
        return productItems.size();
    }

    public void selectSortOption(String option) {
        log.info("Selecting sort: {}", option);
        selectByVisibleText(By.className("product_sort_container"), option);
    }

    public List<String> getProductNames() {
        return driver.findElements(PRODUCT_NAMES).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        return driver.findElements(PRODUCT_PRICES).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public void addToCart(String productName) {
        log.info("Adding to cart: {}", productName);
        productItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name"))
                        .getText().equals(productName))
                .findFirst()
                .ifPresent(item -> item.findElement(By.cssSelector("button")).click());
    }

    public void removeFromCart(String productName) {
        log.info("Removing from cart: {}", productName);
        productItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name"))
                        .getText().equals(productName))
                .findFirst()
                .ifPresent(item -> item.findElement(By.cssSelector("button")).click());
    }

    public String getCartBadgeCount() {
        try {
            return getText(cartBadge);
        } catch (Exception e) {
            return "0";
        }
    }

    public boolean isCartBadgeVisible() {
        try {
            return cartBadge.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickOnProduct(String productName) {
        log.info("Clicking product: {}", productName);
        driver.findElements(PRODUCT_NAMES).stream()
                .filter(el -> el.getText().equals(productName))
                .findFirst()
                .ifPresent(WebElement::click);
    }

    public void goToCart() {
        click(cartLink);
    }
}
