package com.testsigma.bdd.stepdefinitions;

import com.testsigma.bdd.pages.DashboardPage;
import com.testsigma.bdd.pages.LoginPage;
import com.testsigma.bdd.utils.ConfigManager;
import com.testsigma.bdd.utils.ScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class DashboardStepDefinitions {

    private static final Logger log = LogManager.getLogger(DashboardStepDefinitions.class);
    private final ScenarioContext ctx;
    private DashboardPage dashboardPage;
    private LoginPage loginPage;

    public DashboardStepDefinitions(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    private DashboardPage getDashboardPage() {
        if (dashboardPage == null) dashboardPage = new DashboardPage(ctx.getDriver());
        return dashboardPage;
    }

    private LoginPage getLoginPage() {
        if (loginPage == null) loginPage = new LoginPage(ctx.getDriver());
        return loginPage;
    }

    // ---- Shared Background step (also used by Cart scenarios) ----

    @Given("the user is logged in as {string} with password {string}")
    public void theUserIsLoggedInAs(String username, String password) {
        getLoginPage().navigateTo(ConfigManager.getBaseUrl());
        getLoginPage().login(username, password);
        assertThat(ctx.getDriver().getCurrentUrl())
                .as("Login failed - not on inventory page")
                .contains("inventory");
    }

    // ---- Dashboard steps ----

    @Then("the products list should be visible")
    public void theProductsListShouldBeVisible() {
        assertThat(getDashboardPage().areProductsDisplayed())
                .as("Products list not visible on dashboard")
                .isTrue();
    }

    @And("at least {int} product should be displayed")
    public void atLeastProductShouldBeDisplayed(int minCount) {
        assertThat(getDashboardPage().getProductCount())
                .as("Expected at least %d products", minCount)
                .isGreaterThanOrEqualTo(minCount);
    }

    @When("the user selects sort option {string}")
    public void theUserSelectsSortOption(String sortOption) {
        getDashboardPage().selectSortOption(sortOption);
    }

    @Then("products should be sorted by price in ascending order")
    public void productsShouldBeSortedByPriceAscending() {
        List<Double> prices = getDashboardPage().getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            assertThat(prices.get(i))
                    .as("Price at index %d is not <= price at index %d", i, i + 1)
                    .isLessThanOrEqualTo(prices.get(i + 1));
        }
    }

    @Then("products should be sorted alphabetically in ascending order")
    public void productsShouldBeSortedAlphabeticallyAscending() {
        List<String> names = getDashboardPage().getProductNames();
        for (int i = 0; i < names.size() - 1; i++) {
            assertThat(names.get(i).compareToIgnoreCase(names.get(i + 1)))
                    .as("Product '%s' should come before '%s'", names.get(i), names.get(i + 1))
                    .isLessThanOrEqualTo(0);
        }
    }

    @When("the user clicks {string} for product {string}")
    public void theUserClicksForProduct(String action, String productName) {
        if ("Add to cart".equalsIgnoreCase(action)) {
            getDashboardPage().addToCart(productName);
        } else if ("Remove".equalsIgnoreCase(action)) {
            getDashboardPage().removeFromCart(productName);
        }
    }

    @Then("the cart badge count should be {string}")
    public void theCartBadgeCountShouldBe(String expectedCount) {
        assertThat(getDashboardPage().getCartBadgeCount())
                .as("Cart badge count mismatch")
                .isEqualTo(expectedCount);
    }

    @Then("the cart badge should not be visible")
    public void theCartBadgeShouldNotBeVisible() {
        assertThat(getDashboardPage().isCartBadgeVisible())
                .as("Cart badge should not be visible")
                .isFalse();
    }

    @When("the user clicks on product name {string}")
    public void theUserClicksOnProductName(String productName) {
        getDashboardPage().clickOnProduct(productName);
    }

    @Then("the product detail page should be displayed")
    public void theProductDetailPageShouldBeDisplayed() {
        assertThat(ctx.getDriver().getCurrentUrl())
                .as("Not on product detail page")
                .contains("inventory-item");
    }

    @And("the product name {string} should be visible on the detail page")
    public void theProductNameShouldBeVisibleOnDetailPage(String productName) {
        String pageSource = ctx.getDriver().getPageSource();
        assertThat(pageSource)
                .as("Product name not found on detail page")
                .contains(productName);
    }
}
