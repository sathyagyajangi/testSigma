package com.testsigma.bdd.utils;

import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

/**
 * Shared context injected via PicoContainer into every step definition class.
 * Holds the WebDriver instance and any scenario-scoped data.
 */
public class ScenarioContext {

    private WebDriver driver;
    private final Map<String, Object> context = new HashMap<>();

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public void set(String key, Object value) {
        context.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) context.get(key);
    }

    public boolean has(String key) {
        return context.containsKey(key);
    }

    public void clear() {
        context.clear();
    }
}
