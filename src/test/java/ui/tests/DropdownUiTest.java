package ui.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ui.core.BaseUiTest;
import ui.pages.DropdownPage;
import ui.pages.HomePage;

public class DropdownUiTest extends BaseUiTest {

    @Test
    public void dropdown_canSelectOption() {

        HomePage homePage = new HomePage(driver);

        // Navigate to Dropdown page.
        homePage.goToDropdown();

        DropdownPage dropdownPage = new DropdownPage(driver);

        // Select "Option 1" and verify it is selected.
        dropdownPage.selectByText("Option 1");
        Assert.assertEquals(dropdownPage.getSelectedText(), "Option 1");
    }
}