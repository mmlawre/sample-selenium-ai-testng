package ui.core; // Utility classes for UI tests live here.

import org.openqa.selenium.By; // Locator type (id, css selector, xpath, etc.)
import org.openqa.selenium.WebDriver; // Browser driver
import org.openqa.selenium.WebElement; // Element on the page
import org.openqa.selenium.support.ui.ExpectedConditions; // Common "wait until" conditions
import org.openqa.selenium.support.ui.WebDriverWait; // Explicit wait engine

import java.time.Duration; // Used to specify timeouts like "10 seconds"

public class Waits {

    // Default wait time for most UI checks.
    // Keeping this in one place makes the framework easier to tune.
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    // Wait until an element is visible and return it.
    // "Visible" means it's present and displayed (not hidden).
    public static WebElement visible(WebDriver driver, By locator) {

        // WebDriverWait repeatedly checks (polls) until the condition is met or time runs out.
        WebDriverWait wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);

        // Wait until the element located by "locator" becomes visible, then return it.
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}