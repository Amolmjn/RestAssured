package RestAssuredAPIAuthorization;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BearerTokenExampleMethod {

    @Test
    public void createUserWithBearerTokenTest() {

        // Base URI of the API
        RestAssured.baseURI = "https://gorest.co.in";

        // Bearer Token (should be externalized in real projects)
        String bearerToken = "408aefaa52dd37e15424e978e3f404d5b260b924a0eb5d4a0244ec89c20820a1";

        // Request body (JSON payload)
        String requestBody = "{\n" +
                "  \"name\": \"LetsLearn APIs\",\n" +
                "  \"gender\": \"male\",\n" +
                "  \"email\": \"letslearnapi156ceB@gmail.com\",\n" +
                "  \"status\": \"active\"\n" +
                "}";

        // Sending POST request with Bearer Token Authorization
        given()
            .contentType("application/json")           // Request Content-Type
            .accept("application/json")                // Expected response type
            .header("Authorization", "Bearer " + bearerToken)
            .body(requestBody)
        .when()
            .post("/public/v2/users")
        .then()
            .statusCode(201)                            // 201 = Resource Created
            .log().all();                               // Logs full response
    }
}
