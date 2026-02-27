package ui.listeners;

import ui.core.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotListener implements ITestListener {

    // This runs automatically when a test fails.
    @Override
    public void onTestFailure(ITestResult result) {

        // Get the test name (method name) that failed.
        String testName = result.getMethod().getMethodName();

        // Create a timestamp so screenshots don’t overwrite each other.
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        // Where we will store screenshots.
        // We use "target" because Maven often cleans/recreates it automatically.
        Path screenshotsDir = Path.of("target", "screenshots");

        try {
            // Make sure the screenshots folder exists.
            Files.createDirectories(screenshotsDir);

            // Get the current driver from our framework.
            WebDriver driver = DriverFactory.getDriver();

            // Selenium can take a screenshot if the driver supports it (ChromeDriver does).
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Build a friendly filename like: loginTest_20260226_153000.png
            Path destination = screenshotsDir.resolve(testName + "_" + timestamp + ".png");

            // Copy the screenshot file to our destination.
            Files.copy(screenshotFile.toPath(), destination);

            System.out.println("Saved screenshot: " + destination.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Failed to save screenshot for test: " + testName);
            e.printStackTrace();
        } catch (Exception e) {
            // This catches cases where driver is null (ex: failure before browser starts).
            System.out.println("Could not capture screenshot for test: " + testName);
            e.printStackTrace();
        }
    }
}