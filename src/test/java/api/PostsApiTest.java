package api; // This test class is in the "api" package.

import api.models.Post;
import io.restassured.http.ContentType; // Used to tell REST Assured we expect JSON.
import org.testng.annotations.Test;     // Marks methods as TestNG test cases.

import static io.restassured.RestAssured.given; // Static import for readable fluent syntax.
import static org.hamcrest.Matchers.*;          // Hamcrest matchers used for assertions (equalTo, notNullValue, etc.)

// This class extends ApiBaseTest so it inherits the shared setup (baseURI).
public class PostsApiTest extends ApiBaseTest {

    // @Test tells TestNG this method is a test case.
    @Test
    public void getPostById_returnsExpectedFields() {

        // given() = "test setup" (headers, params, request body, etc.)
        given()
                // Tell the API: "I accept JSON responses".
                // It's not always required, but it's good practice and clearer.
                .accept(ContentType.JSON)

                // when() = "do the action"
                .when()
                // Make a GET request to /posts/1 (base URI comes from ApiBaseTest).
                .get("/posts/1")

                // then() = "assert the results"
                .then()
                // Assert HTTP status code 200 means the call succeeded.
                .statusCode(200)

                // Assert server responded with JSON content type.
                .contentType(ContentType.JSON)

                // Validate response body fields:
                // - id should be exactly 1
                .body("id", equalTo(1))

                // - userId should exist (not null)
                .body("userId", notNullValue())

                // - title should exist and not be empty
                .body("title", not(isEmptyOrNullString()))

                // - body should exist and not be empty
                .body("body", not(isEmptyOrNullString()));
    }

    @Test
    public void getPosts_returnsNonEmptyList() {

        // We call the endpoint that returns many posts.
        given()
                .accept(ContentType.JSON)

                .when()
                // GET /posts returns a JSON array/list of posts.
                .get("/posts")

                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)

                // "$" refers to the root of the JSON response.
                // Here the root is an array, so we assert it is not empty.
                .body("$", is(not(empty())))

                // Also assert the array size is > 0 (extra clarity).
                .body("size()", greaterThan(0));
    }

    @Test
    public void createPost_withPostRequest_returnsCreatedPost() {

        // Build a request body using our Post model.
        // REST Assured will convert this Java object to JSON automatically.
        Post newPost = new Post(
                1,                          // userId
                "My demo title",            // title
                "My demo body content"      // body
        );

        given()
                // Tell the server we are sending JSON in the request body.
                .contentType(ContentType.JSON)

                // Tell the server we want JSON back.
                .accept(ContentType.JSON)

                // Attach the request body (REST Assured will serialize it to JSON).
                .body(newPost)

                .when()
                // POST /posts creates a new "post" (fake create for JSONPlaceholder).
                .post("/posts")

                .then()
                // JSONPlaceholder typically returns 201 for creation.
                .statusCode(201)
                .contentType(ContentType.JSON)

                // Validate the response contains what we sent.
                .body("userId", equalTo(1))
                .body("title", equalTo("My demo title"))
                .body("body", equalTo("My demo body content"))

                // JSONPlaceholder usually returns id = 101 for a new post.
                // We don't want to hard-code that too tightly, but we can validate it's present.
                .body("id", notNullValue());
    }

    @Test
    public void updatePost_withPutRequest_returnsUpdatedPost() {

        // We'll "update" post id=1.
        // JSONPlaceholder won't truly persist it, but it returns a realistic response.
        Post updatedPost = new Post(
                1,
                "Updated title",
                "Updated body"
        );

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(updatedPost)

                .when()
                // PUT /posts/1 updates post with id=1 (fake update).
                .put("/posts/1")

                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)

                // Validate response shows the updated values.
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", equalTo("Updated title"))
                .body("body", equalTo("Updated body"));
    }

    @Test
    public void deletePost_returnsSuccessStatus() {

        given()
                .accept(ContentType.JSON)

                .when()
                // DELETE /posts/1 deletes post id=1 (fake delete).
                .delete("/posts/1")

                .then()
                // JSONPlaceholder returns 200 on delete.
                .statusCode(200);
    }









}