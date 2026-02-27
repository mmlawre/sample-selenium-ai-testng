package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ui.core.Waits; // Our helper for stable waits

public class LoginPage {

    private final WebDriver driver;

    // Locators for fields and button.
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");

    // Locators for messages after login attempt.
    private final By flashMessage = By.id("flash");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Fill username + password and click Login.
    // Keeping this as one method makes tests short and readable.
    public void login(String username, String password) {
        driver.findElement(usernameInput).clear();        // Clear any existing text.
        driver.findElement(usernameInput).sendKeys(username); // Type username.

        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);

        driver.findElement(loginButton).click(); // Submit the login form.
    }

 //   old way was failing because not waiting
//    public String getFlashMessage() {
//        return driver.findElement(flashMessage).getText();
//    }

    // Get the message shown after login attempt (success or failure).

    public String getFlashMessage() {
        // Wait until the message is visible before trying to read it.
        // This prevents "NoSuchElementException" when the page is still updating.
        return Waits.visible(driver, flashMessage).getText();
    }


}