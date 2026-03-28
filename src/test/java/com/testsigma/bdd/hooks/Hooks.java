package com.testsigma.bdd.hooks;

import com.testsigma.bdd.utils.ConfigManager;
import com.testsigma.bdd.utils.DriverManager;
import com.testsigma.bdd.utils.ScenarioContext;
import com.testsigma.bdd.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);
    private final ScenarioContext scenarioContext;

    // PicoContainer injects this
    public Hooks(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        log.info("========================================");
        log.info("START: {}", scenario.getName());
        log.info("Tags: {}", scenario.getSourceTagNames());
        log.info("========================================");

        String browser  = ConfigManager.getBrowser();
        boolean headless = ConfigManager.isHeadless();

        DriverManager.initDriver(browser, headless);
        scenarioContext.setDriver(DriverManager.getDriver());
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        log.info("========================================");
        log.info("END: {} | Status: {}", scenario.getName(), scenario.getStatus());

        if (scenario.isFailed() && ConfigManager.isScreenshotOnFailure()) {
            log.info("Capturing failure screenshot");
            ScreenshotUtils.attachToScenario(scenarioContext.getDriver(), scenario);
            ScreenshotUtils.saveToFile(scenarioContext.getDriver(), scenario.getName());
        }

        DriverManager.quitDriver();
        scenarioContext.clear();
        log.info("========================================");
    }

    /**
     * Optional: take screenshot after every failed step (not just end of scenario).
     * Uncomment if you need step-level screenshots.
     */
    // @AfterStep
    // public void afterStep(Scenario scenario) {
    //     if (scenario.isFailed()) {
    //         ScreenshotUtils.attachToScenario(scenarioContext.getDriver(), scenario);
    //     }
    // }
}
