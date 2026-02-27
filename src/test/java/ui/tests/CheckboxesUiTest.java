package ui.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ui.core.BaseUiTest;
import ui.pages.CheckboxesPage;
import ui.pages.HomePage;

public class CheckboxesUiTest extends BaseUiTest {

    @Test
    public void checkbox_canBeToggledOnAndOff() {

        HomePage homePage = new HomePage(driver);

        // Navigate to the Checkboxes page.
        homePage.goToCheckboxes();

        // Interact with checkboxes using the page object.
        CheckboxesPage checkboxesPage = new CheckboxesPage(driver);

        // We'll use the first checkbox (index 0).
        var checkbox = checkboxesPage.getCheckbox(0);

        // Remember starting state.
        boolean initiallySelected = checkbox.isSelected();

        // Click to toggle state.
        checkbox.click();

        // After click, state should be different.
        boolean afterClickSelected = checkbox.isSelected();
        Assert.assertNotEquals(afterClickSelected, initiallySelected,
                "Checkbox state should change after clicking.");

        // Click again to toggle back.
        checkbox.click();

        // Now state should match the original state again.
        boolean finalSelected = checkbox.isSelected();
        Assert.assertEquals(finalSelected, initiallySelected,
                "Checkbox should return to original state after clicking twice.");
    }
}
