package ui.pages; // Page classes that represent UI pages.

import org.openqa.selenium.By; // Locator mechanism (how we find elements on screen).
import org.openqa.selenium.WebDriver; // Browser driver.

public class HomePage {

    // Store the driver so this page can interact with the browser.
    private final WebDriver driver;

    // A locator for the "Form Authentication" link on the home page.
    // We keep locators in page classes (not tests) for maintainability.
    private final By formAuthLink = By.linkText("Form Authentication");

    // A locator for the "Checkboxes" link.
    private final By checkboxesLink = By.linkText("Checkboxes");

    public HomePage(WebDriver driver) {
        // Save the driver passed in from the test.
        this.driver = driver;
    }

    // Click the Form Authentication link and return a new page object for the login page.
    public void goToFormAuthentication() {
        driver.findElement(formAuthLink).click();
    }

    // Click the Checkboxes link.
    public void goToCheckboxes() {
        driver.findElement(checkboxesLink).click();
    }

    // Locator for the "Dropdown" link.
    private final By dropdownLink = By.linkText("Dropdown");

    // Locator for "Add/Remove Elements" link.
    private final By addRemoveElementsLink = By.linkText("Add/Remove Elements");

    // Locator for "Dynamic Loading" link.
    private final By dynamicLoadingLink = By.linkText("Dynamic Loading");


    // Click the Dropdown link.
    public void goToDropdown() {
        driver.findElement(dropdownLink).click();
    }

    // Click Add/Remove Elements link.
    public void goToAddRemoveElements() {
        driver.findElement(addRemoveElementsLink).click();
    }

    // Click Dynamic Loading link.
    public void goToDynamicLoading() {
        driver.findElement(dynamicLoadingLink).click();
    }

}