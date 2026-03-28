package com.testsigma.bdd.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // ---- Locators ----
    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    // ---- Constructor ----
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ---- Page Actions ----

    public void enterUsername(String username) {
        log.info("Entering username: {}", username);
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        log.info("Entering password");
        type(passwordField, password);
    }

    public void clickLogin() {
        log.info("Clicking login button");
        click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
