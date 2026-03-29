package com.hydra.config;

import java.io.FileInputStream;
import java.util.Properties;

/**
 * Configuration Manager - Reads configuration properties
 */
public class ConfigManager {
    private static Properties properties;
    private static volatile ConfigManager instance;

    private ConfigManager() {
        loadProperties();
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    private void loadProperties() {
        properties = new Properties();
        String configPath = "src/test/resources/properties/config.properties";
        try (FileInputStream fileInputStream = new FileInputStream(configPath)) {
            properties.load(fileInputStream);
        } catch (Exception e) {
            // Use defaults if file not found
        }
    }

    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public String getApplicationURL() {
        return getProperty("app.url", "https://www.google.com");
    }

    public String getBrowser() {
        return getProperty("browser", "chrome");
    }

    public long getImplicitWait() {
        return Long.parseLong(getProperty("implicit.wait", "10"));
    }

    public long getExplicitWait() {
        return Long.parseLong(getProperty("explicit.wait", "20"));
    }

    public long getPageLoadTimeout() {
        return Long.parseLong(getProperty("pageload.wait", "30"));
    }

    public boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(getProperty("screenshot.on.failure", "true"));
    }

    public String getScreenshotPath() {
        return getProperty("screenshot.path", "screenshots/");
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless.mode", "false"));
    }
}
