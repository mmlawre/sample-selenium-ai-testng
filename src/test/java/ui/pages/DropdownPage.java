package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

// Page Object for the Dropdown page.
public class DropdownPage {

    private final WebDriver driver;

    // Locator for the dropdown element.
    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        this.driver = driver;
    }

    // Select an option by visible text (ex: "Option 1").
    public void selectByText(String visibleText) {
        Select select = new Select(driver.findElement(dropdown));
        select.selectByVisibleText(visibleText);
    }

    // Return currently selected option text.
    public String getSelectedText() {
        Select select = new Select(driver.findElement(dropdown));
        return select.getFirstSelectedOption().getText();
    }
}