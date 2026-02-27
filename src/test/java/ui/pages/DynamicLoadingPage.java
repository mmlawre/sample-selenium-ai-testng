package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ui.core.Waits;

public class DynamicLoadingPage {

    private final WebDriver driver;

    // Link to Example 1.
    private final By example1Link = By.linkText("Example 1: Element on page that is hidden");

    // Start button on Example 1 page.
    private final By startButton = By.cssSelector("#start button");

    // "Hello World!" element that appears when loading is done.
    private final By finishText = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToExample1() {
        driver.findElement(example1Link).click();
    }

    public void clickStart() {
        driver.findElement(startButton).click();
    }

    public String waitForFinishTextAndGetIt() {
        // We wait until the finish text is visible, then read it.
        return Waits.visible(driver, finishText).getText();
    }
}