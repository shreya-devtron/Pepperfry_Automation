package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;

    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fis);
            logger.info("[ConfigReader] Configuration file loaded successfully");
            fis.close();
        } catch (IOException e) {
            logger.error("[ConfigReader] Error loading configuration file: " + e.getMessage());
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getBaseUrl() {
        return properties.getProperty("baseUrl", "https://www.pepperfry.com/");
    }

    public static String getBrowser() {
        return properties.getProperty("browser", "chrome");
    }

    public static long getImplicitWait() {
        return Long.parseLong(properties.getProperty("implicitWait", "10"));
    }

    public static long getExplicitWait() {
        return Long.parseLong(properties.getProperty("explicitWait", "15"));
    }

    public static long getPageLoadTimeout() {
        return Long.parseLong(properties.getProperty("pageLoadTimeout", "30"));
    }

    public static String getCategory() {
        return properties.getProperty("category", "furniture");
    }
}