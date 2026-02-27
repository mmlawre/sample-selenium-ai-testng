package ui.core; // Base UI test utilities live here.

import core.Config; // Reads base URL from config.
import org.openqa.selenium.WebDriver; // Browser driver interface.
import org.testng.annotations.AfterMethod; // Runs after each test method.
import org.testng.annotations.BeforeMethod; // Runs before each test method.
import org.testng.annotations.Listeners;
import ui.listeners.ScreenshotListener;

@Listeners(ScreenshotListener.class)
public class BaseUiTest {

    // We'll keep a protected reference so child test classes can use "driver".
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Create a fresh browser before each test for clean isolation.
        DriverFactory.createDriver();

        // Get the newly created driver.
        driver = DriverFactory.getDriver();

        // Navigate to the base UI URL so tests can start from a consistent place.
        driver.get(Config.get("baseUiUrl"));
    }

    @AfterMethod
    public void tearDown() {
        // Always quit the browser to avoid leaving "zombie" Chrome processes running.
        DriverFactory.quitDriver();
    }
}