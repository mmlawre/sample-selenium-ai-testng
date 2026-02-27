package ui.core; // Shared UI setup code goes here.

import core.Config; // Reads settings from config.properties.
import io.github.bonigarcia.wdm.WebDriverManager; // Automatically manages the correct browser driver.
import org.openqa.selenium.WebDriver; // Selenium's main browser control interface.
import org.openqa.selenium.chrome.ChromeDriver; // Driver for Chrome browser.
import org.openqa.selenium.chrome.ChromeOptions; // Lets us configure Chrome (headless, etc.).

import java.time.Duration; // Used for timeouts.

public class DriverFactory {

    // We store the WebDriver in a ThreadLocal so the framework can scale to parallel execution later.
    // ThreadLocal = each test thread gets its own driver instance.
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    // This method creates a driver and stores it in ThreadLocal.
    public static void createDriver() {

        // Read "browser" value from config (ex: chrome).
        String browser = Config.get("browser").toLowerCase();

        // Read "headless" value from config (true/false).
        boolean headless = Boolean.parseBoolean(Config.get("headless"));

        // For this step, we’ll implement Chrome only.
        // (We can easily add Firefox later using the same pattern.)
        if (!browser.equals("chrome")) {
            throw new RuntimeException("Unsupported browser in config.properties: " + browser);
        }

        // Tell WebDriverManager to download/use a compatible ChromeDriver automatically.
        // This prevents "driver executable not found" problems.
        WebDriverManager.chromedriver().setup();

        // ChromeOptions lets us configure how Chrome starts.
        ChromeOptions options = new ChromeOptions();

        // If headless=true, Chrome runs without opening a visible window (great for CI servers).
        if (headless) {
            options.addArguments("--headless=new");
        }

        // Helpful stability options:
        options.addArguments("--window-size=1400,900"); // Consistent window size makes UI tests more stable.
        options.addArguments("--remote-allow-origins=*"); // Reduces certain ChromeDriver connection issues.

        // Create the actual Selenium driver instance.
        WebDriver driver = new ChromeDriver(options);

        // Set a global "page load timeout" so navigation doesn't hang forever.
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        // Store the driver for this test thread.
        driverThreadLocal.set(driver);
    }

    // This method gives tests access to the driver created for their thread.
    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new RuntimeException("WebDriver was not created. Did you forget to call DriverFactory.createDriver()?");
        }
        return driver;
    }

    // This method closes the browser and cleans up ThreadLocal storage.
    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();

        if (driver != null) {
            driver.quit(); // Close all browser windows and end the WebDriver session.
            driverThreadLocal.remove(); // Remove it from ThreadLocal to avoid memory leaks.
        }
    }
}