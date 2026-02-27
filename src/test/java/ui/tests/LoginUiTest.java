package ui.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ui.core.BaseUiTest;
import ui.pages.HomePage;
import ui.pages.LoginPage;

public class LoginUiTest extends BaseUiTest {

    @Test
    public void login_withInvalidCredentials_showsErrorMessage() {

        // HomePage represents the main page that lists all the example links.
        HomePage homePage = new HomePage(driver);

        // Go to the login page.
        homePage.goToFormAuthentication();

        // Create LoginPage object to interact with login screen.
        LoginPage loginPage = new LoginPage(driver);

        // Use invalid credentials on purpose.
        loginPage.login("wrongUser", "wrongPass");

        // Read the message shown on the page.
        String message = loginPage.getFlashMessage();

        // Validate the message contains expected text.
        // We use "contains" instead of exact match because the site includes extra characters/spaces.
        Assert.assertTrue(message.contains("Your username is invalid!"),
                "Expected an invalid username message, but got: " + message);
    }
}