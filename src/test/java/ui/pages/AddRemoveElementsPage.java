package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddRemoveElementsPage {

    private final WebDriver driver;

    // Button that adds a "Delete" button each time you click it.
    private final By addElementButton = By.cssSelector("button[onclick='addElement()']");

    // Locator for all "Delete" buttons currently on the page.
    private final By deleteButtons = By.cssSelector("button.added-manually");

    public AddRemoveElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click the "Add Element" button.
    public void clickAddElement() {
        driver.findElement(addElementButton).click();
    }

    // Return how many Delete buttons exist right now.
    public int getDeleteButtonCount() {
        return driver.findElements(deleteButtons).size();
    }

    // Click the first Delete button (if it exists).
    public void clickFirstDelete() {
        driver.findElements(deleteButtons).get(0).click();
    }
}