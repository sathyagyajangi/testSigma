package com.testsigma.bdd.stepdefinitions;

import com.testsigma.bdd.pages.CartPage;
import com.testsigma.bdd.pages.CheckoutPage;
import com.testsigma.bdd.pages.DashboardPage;
import com.testsigma.bdd.utils.ScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static org.assertj.core.api.Assertions.assertThat;

public class CartStepDefinitions {

    private static final Logger log = LogManager.getLogger(CartStepDefinitions.class);
    private final ScenarioContext ctx;
    private DashboardPage dashboardPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    public CartStepDefinitions(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    private DashboardPage getDashboard() {
        if (dashboardPage == null) dashboardPage = new DashboardPage(ctx.getDriver());
        return dashboardPage;
    }

    private CartPage getCartPage() {
        if (cartPage == null) cartPage = new CartPage(ctx.getDriver());
        return cartPage;
    }

    private CheckoutPage getCheckoutPage() {
        if (checkoutPage == null) checkoutPage = new CheckoutPage(ctx.getDriver());
        return checkoutPage;
    }

    @When("the user adds {string} to the cart")
    public void theUserAddsToTheCart(String productName) {
        getDashboard().addToCart(productName);
    }

    @Then("the cart should contain {int} item(s)")
    public void theCartShouldContainItems(int expectedCount) {
        assertThat(getDashboard().getCartBadgeCount())
                .as("Cart item count mismatch")
                .isEqualTo(String.valueOf(expectedCount));
    }

    @And("the cart should contain {string}")
    public void theCartShouldContain(String itemName) {
        getDashboard().goToCart();
        assertThat(getCartPage().containsItem(itemName))
                .as("Cart does not contain: " + itemName)
                .isTrue();
    }

    @Given("the user has {string} in the cart")
    public void theUserHasInTheCart(String productName) {
        getDashboard().addToCart(productName);
    }

    @When("the user navigates to the cart page")
    public void theUserNavigatesToTheCartPage() {
        getDashboard().goToCart();
    }

    @And("the user removes {string} from the cart")
    public void theUserRemovesFromTheCart(String itemName) {
        getCartPage().removeItem(itemName);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assertThat(getCartPage().isCartEmpty())
                .as("Cart is not empty")
                .isTrue();
    }

    @And("the user clicks {string}")
    public void theUserClicks(String buttonText) {
        switch (buttonText) {
            case "Continue Shopping":
                getCartPage().clickContinueShopping();
                break;
            case "Checkout":
                getCartPage().clickCheckout();
                break;
            case "Continue":
                getCheckoutPage().clickContinue();
                break;
            case "Finish":
                getCheckoutPage().clickFinish();
                break;
            default:
                throw new IllegalArgumentException("Unknown button: " + buttonText);
        }
    }

    @Then("the user should be on the products page")
    public void theUserShouldBeOnTheProductsPage() {
        assertThat(ctx.getDriver().getCurrentUrl())
                .as("Not on products/inventory page")
                .contains("inventory");
    }

    @Then("the checkout information page should be displayed")
    public void theCheckoutInformationPageShouldBeDisplayed() {
        assertThat(ctx.getDriver().getCurrentUrl())
                .as("Not on checkout information page")
                .contains("checkout-step-one");
    }

    @And("the user enters first name {string}")
    public void theUserEntersFirstName(String firstName) {
        getCheckoutPage().enterFirstName(firstName);
    }

    @And("the user enters last name {string}")
    public void theUserEntersLastName(String lastName) {
        getCheckoutPage().enterLastName(lastName);
    }

    @And("the user enters postal code {string}")
    public void theUserEntersPostalCode(String postalCode) {
        getCheckoutPage().enterPostalCode(postalCode);
    }

    @Then("the checkout overview page should be displayed")
    public void theCheckoutOverviewPageShouldBeDisplayed() {
        assertThat(ctx.getDriver().getCurrentUrl())
                .as("Not on checkout overview page")
                .contains("checkout-step-two");
    }

    @Then("the order confirmation message {string} should be displayed")
    public void theOrderConfirmationMessageShouldBeDisplayed(String expectedMessage) {
        assertThat(getCheckoutPage().getConfirmationMessage())
                .as("Order confirmation message mismatch")
                .contains(expectedMessage);
    }
}
