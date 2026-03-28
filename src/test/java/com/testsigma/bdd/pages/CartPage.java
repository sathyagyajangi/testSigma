package com.testsigma.bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    // ---- Locators ----
    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    // ---- Constructor ----
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // ---- Page Actions ----

    public int getCartItemCount() {
        return cartItems.size();
    }

    public boolean isCartEmpty() {
        return cartItems.isEmpty();
    }

    public List<String> getCartItemNames() {
        return cartItems.stream()
                .map(item -> item.findElement(By.className("inventory_item_name")).getText())
                .collect(Collectors.toList());
    }

    public boolean containsItem(String itemName) {
        return getCartItemNames().contains(itemName);
    }

    public void removeItem(String itemName) {
        log.info("Removing from cart: {}", itemName);
        cartItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name"))
                        .getText().equals(itemName))
                .findFirst()
                .ifPresent(item -> item.findElement(By.cssSelector("button[id^='remove']")).click());
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }

    public void clickCheckout() {
        click(checkoutButton);
    }
}
