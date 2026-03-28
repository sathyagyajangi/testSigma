package com.testsigma.bdd.utils;

import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtils() {}

    /**
     * Takes screenshot and attaches it to the Cucumber Scenario report.
     * Call this from Hooks on failure.
     */
    public static void attachToScenario(WebDriver driver, Scenario scenario) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png",
                    "Screenshot - " + scenario.getName());
            log.info("Screenshot attached to scenario: {}", scenario.getName());
        } catch (Exception e) {
            log.error("Failed to take screenshot for scenario: {}", scenario.getName(), e);
        }
    }

    /**
     * Saves screenshot to disk and returns the file path.
     */
    public static String saveToFile(WebDriver driver, String scenarioName) {
        String screenshotDir = ConfigManager.getScreenshotPath();
        try {
            Files.createDirectories(Paths.get(screenshotDir));
            String filename = scenarioName.replaceAll("[^a-zA-Z0-9]", "_")
                    + "_" + LocalDateTime.now().format(FORMATTER) + ".png";
            Path targetPath = Paths.get(screenshotDir, filename);

            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(targetPath, screenshot);
            log.info("Screenshot saved: {}", targetPath);
            return targetPath.toString();
        } catch (IOException e) {
            log.error("Failed to save screenshot", e);
            return "";
        }
    }
}
