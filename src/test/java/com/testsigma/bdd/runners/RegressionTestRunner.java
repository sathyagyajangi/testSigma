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
        tags = "@regression",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/regression/cucumber.html",
                "json:target/cucumber-reports/regression/cucumber.json",
                "junit:target/cucumber-reports/regression/cucumber.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        dryRun = false
)
public class RegressionTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
