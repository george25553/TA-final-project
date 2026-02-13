package org.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {

        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("configurations.properties")) {
            if (is != null) {
                properties.load(is);
            } else {

                try (FileInputStream fis = new FileInputStream("src/test/resources/configurations.properties")) {
                    properties.load(fis);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configurations.properties", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getBaseUrl() {
        return getProperty("base.url");
    }

    public static String getApiBaseUrl() {
        return getProperty("api.base.url");
    }

    public static String getBrowser() {
        return getProperty("browser");
    }

    public static int getExplicitWait() {
        String value = getProperty("explicit.wait");
        return (value == null || value.isBlank()) ? 15 : Integer.parseInt(value);
    }
}
