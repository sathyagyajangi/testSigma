package com.testsigma.bdd.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.testsigma.bdd.stepdefinitions",
                "com.testsigma.bdd.hooks"
        },
        tags = "@smoke123",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/smoke/cucumber.html",
                "json:target/cucumber-reports/smoke/cucumber.json",
                "junit:target/cucumber-reports/smoke/cucumber.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        dryRun = false
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
