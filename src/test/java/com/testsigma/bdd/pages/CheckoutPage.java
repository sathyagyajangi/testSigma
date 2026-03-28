package com.testsigma.bdd.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    // ---- Locators ----
    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "complete-header")
    private WebElement confirmationHeader;

    @FindBy(className = "title")
    private WebElement pageTitle;

    // ---- Constructor ----
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ---- Page Actions ----

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public void enterFirstName(String firstName) {
        type(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        type(lastNameField, lastName);
    }

    public void enterPostalCode(String postalCode) {
        type(postalCodeField, postalCode);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void clickFinish() {
        click(finishButton);
    }

    public String getConfirmationMessage() {
        return getText(confirmationHeader);
    }

    public boolean isConfirmationDisplayed() {
        try {
            return confirmationHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
