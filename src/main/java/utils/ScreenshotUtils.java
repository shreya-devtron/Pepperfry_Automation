package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtils.class);
    private static final String SCREENSHOT_PATH = "screenshots/";

    static {
        File screenshotDir = new File(SCREENSHOT_PATH);
        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
            logger.info("[ScreenshotUtils] Screenshot directory created: " + SCREENSHOT_PATH);
        }
    }

    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File source = screenshot.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String filename = SCREENSHOT_PATH + testName + "_" + timestamp + ".png";

            Files.copy(source.toPath(), Paths.get(filename));
            logger.info("[ScreenshotUtils] Screenshot captured: " + filename);
            return filename;
        } catch (Exception e) {
            logger.error("[ScreenshotUtils] Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }
}