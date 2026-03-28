package com.testsigma.bdd.stepdefinitions;

import com.testsigma.bdd.pages.LoginPage;
import com.testsigma.bdd.utils.ConfigManager;
import com.testsigma.bdd.utils.ScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginStepDefinitions {

    private static final Logger log = LogManager.getLogger(LoginStepDefinitions.class);
    private final ScenarioContext ctx;
    private LoginPage loginPage;

    // PicoContainer injects ScenarioContext
    public LoginStepDefinitions(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    private LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(ctx.getDriver());
        }
        return loginPage;
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        String url = ConfigManager.getBaseUrl();
        log.info("Navigating to login page: {}", url);
        getLoginPage().navigateTo(url);
    }

    @When("the user enters username {string}")
    public void theUserEntersUsername(String username) {
        getLoginPage().enterUsername(username);
    }

    @And("the user enters password {string}")
    public void theUserEntersPassword(String password) {
        getLoginPage().enterPassword(password);
    }

    @And("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        getLoginPage().clickLogin();
    }

    @Then("the user should be redirected to the dashboard")
    public void theUserShouldBeRedirectedToTheDashboard() {
        String currentUrl = ctx.getDriver().getCurrentUrl();
        log.info("Current URL after login: {}", currentUrl);
        assertThat(currentUrl)
                .as("URL should contain 'inventory' after login")
                .contains("inventory");
    }

    @And("the dashboard title should be {string}")
    public void theDashboardTitleShouldBe(String expectedTitle) {
        String actual = ctx.getDriver().findElement(
                org.openqa.selenium.By.className("title")).getText();
        assertThat(actual)
                .as("Dashboard title mismatch")
                .isEqualTo(expectedTitle);
    }

    @Then("an error message {string} should be displayed")
    public void anErrorMessageShouldBeDisplayed(String expectedError) {
        String actualError = getLoginPage().getErrorMessage();
        log.info("Error message displayed: {}", actualError);
        assertThat(actualError)
                .as("Login error message mismatch")
                .contains(expectedError);
    }

    @Then("the login result should be {string}")
    public void theLoginResultShouldBe(String expectedResult) {
        if ("success".equalsIgnoreCase(expectedResult)) {
            assertThat(ctx.getDriver().getCurrentUrl())
                    .as("Expected successful login")
                    .contains("inventory");
        } else {
            assertThat(getLoginPage().isErrorMessageDisplayed())
                    .as("Expected login failure error")
                    .isTrue();
        }
    }
}
