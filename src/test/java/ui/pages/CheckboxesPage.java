package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage {

    private final WebDriver driver;

    // This locator finds the checkboxes inside the page.
    // The page has two checkboxes.
    private final By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Return all checkbox elements.
    public List<WebElement> getAllCheckboxes() {
        return driver.findElements(checkboxes);
    }

    // Convenience: get checkbox by index (0 = first checkbox, 1 = second checkbox).
    public WebElement getCheckbox(int index) {
        return getAllCheckboxes().get(index);
    }
}