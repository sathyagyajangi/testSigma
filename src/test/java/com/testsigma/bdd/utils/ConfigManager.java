package com.testsigma.bdd.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

    private static final Logger log = LogManager.getLogger(ConfigManager.class);
    private static final Properties props = new Properties();
    private static final String CONFIG_PATH =
            "src/test/resources/config/config.properties";

    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            props.load(fis);
            log.info("Config loaded from: {}", CONFIG_PATH);
        } catch (IOException e) {
            log.error("Failed to load config.properties", e);
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    private ConfigManager() {}

    public static String get(String key) {
        // System property overrides file (useful for CI/CD -D flags)
        String sysVal = System.getProperty(key);
        if (sysVal != null && !sysVal.isBlank()) return sysVal;
        return props.getProperty(key, "");
    }

    public static String getBaseUrl() {
        String env = get("env").isEmpty() ? "staging" : get("env");
        return get("base.url." + env);
    }

    public static String getBrowser() {
        String browser = System.getProperty("browser");
        return (browser != null && !browser.isBlank()) ? browser : get("browser");
    }

    public static boolean isHeadless() {
        String headless = System.getProperty("headless");
        if (headless != null) return Boolean.parseBoolean(headless);
        return Boolean.parseBoolean(get("headless"));
    }

    public static long getImplicitWait() {
        return Long.parseLong(get("implicit.wait").isEmpty() ? "10" : get("implicit.wait"));
    }

    public static long getExplicitWait() {
        return Long.parseLong(get("explicit.wait").isEmpty() ? "20" : get("explicit.wait"));
    }

    public static long getPageLoadTimeout() {
        return Long.parseLong(get("page.load.timeout").isEmpty() ? "30" : get("page.load.timeout"));
    }

    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(get("screenshot.on.failure"));
    }

    public static String getScreenshotPath() {
        return get("screenshot.path");
    }
}
