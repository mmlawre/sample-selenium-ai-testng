package api; // API tests and shared API setup live in the "api" package.

import core.Config;                 // Our config reader class.
import io.restassured.RestAssured;  // REST Assured entry point (stores global API configuration).
import org.testng.annotations.BeforeClass; // TestNG annotation that runs once before tests in the class.

public class ApiBaseTest {

    // @BeforeClass means: run this method once before any @Test methods in a given test class.
    // This is perfect for shared setup like base URL.
    @BeforeClass
    public void setupApi() {

        // Set the REST Assured base URI.
        // After this, calling get("/posts/1") will actually go to:
        // https://jsonplaceholder.typicode.com/posts/1
        RestAssured.baseURI = Config.get("apiBaseUrlJsonPlaceholder");
    }
}