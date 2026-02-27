package ui.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ui.core.BaseUiTest;
import ui.pages.DynamicLoadingPage;
import ui.pages.HomePage;

public class DynamicLoadingUiTest extends BaseUiTest {

    @Test
    public void dynamicLoading_example1_showsHelloWorldAfterStart() {

        HomePage homePage = new HomePage(driver);
        homePage.goToDynamicLoading();

        DynamicLoadingPage dynamicLoadingPage = new DynamicLoadingPage(driver);

        // Go into Example 1.
        dynamicLoadingPage.goToExample1();

        // Trigger the loading.
        dynamicLoadingPage.clickStart();

        // Wait for "Hello World!" and verify it.
        String text = dynamicLoadingPage.waitForFinishTextAndGetIt();
        Assert.assertEquals(text, "Hello World!");
    }
}