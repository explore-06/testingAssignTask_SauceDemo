package com.qa.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static ConfigReader instance;
    private final Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config/config.properties";

    private ConfigReader() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties.load(fis);
            logger.info("Configuration loaded successfully from: {}", CONFIG_PATH);
        } catch (IOException e) {
            logger.error("Failed to load config.properties: {}", e.getMessage());
            throw new RuntimeException("Cannot load configuration file: " + CONFIG_PATH, e);
        }
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property '{}' not found in config.properties", key);
        }
        return value;
    }

    public String getBaseUrl()         { return getProperty("base.url"); }
    public String getBrowser()         { return getProperty("browser"); }
    public boolean isHeadless()        { return Boolean.parseBoolean(getProperty("headless")); }
    public int getImplicitWait()       { return Integer.parseInt(getProperty("implicit.wait")); }
    public int getExplicitWait()       { return Integer.parseInt(getProperty("explicit.wait")); }
    public int getPageLoadTimeout()    { return Integer.parseInt(getProperty("page.load.timeout")); }
    public String getValidUsername()   { return getProperty("valid.username"); }
    public String getValidPassword()   { return getProperty("valid.password"); }
    public String getInvalidUsername() { return getProperty("invalid.username"); }
    public String getInvalidPassword() { return getProperty("invalid.password"); }
    public String getLockedUsername()  { return getProperty("locked.username"); }
    public String getScreenshotPath()  { return getProperty("screenshot.path"); }
    public String getReportPath()      { return getProperty("report.path"); }
}
