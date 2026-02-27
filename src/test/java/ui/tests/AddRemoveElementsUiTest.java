package ui.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ui.core.BaseUiTest;
import ui.pages.AddRemoveElementsPage;
import ui.pages.HomePage;

public class AddRemoveElementsUiTest extends BaseUiTest {

    @Test
    public void addAndRemoveElement_changesDeleteButtonCount() {

        HomePage homePage = new HomePage(driver);
        homePage.goToAddRemoveElements();

        AddRemoveElementsPage page = new AddRemoveElementsPage(driver);

        // Starting count should be 0.
        Assert.assertEquals(page.getDeleteButtonCount(), 0);

        // Add two delete buttons.
        page.clickAddElement();
        page.clickAddElement();

        Assert.assertEquals(page.getDeleteButtonCount(), 2);

        // Remove one delete button.
        page.clickFirstDelete();
        Assert.assertEquals(page.getDeleteButtonCount(), 1);
    }
}