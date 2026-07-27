package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostMethodExample2 {

    @Test
    public void createObject_PostRequest() {

        // Step 1: Set Base URI of the API
        RestAssured.baseURI = "https://api.restful-api.dev";

        // Step 2: Create Request Body (Payload)
        // This JSON will be sent in the POST request
        String requestBody = "{\n" +
                "  \"name\": \"Dell SuperSonic\",\n" +
                "  \"data\": {\n" +
                "    \"year\": 2012,\n" +
                "    \"price\": 1849.99,\n" +
                "    \"CPU model\": \"Intel Core i9\",\n" +
                "    \"Hard disk size\": \"1 TB\"\n" +
                "  }\n" +
                "}";

        // Step 3: Send POST request and validate response
        given()                                // Specify request details
            .header("Content-Type", "application/json") // Set content type
            .body(requestBody)                // Attach request body
        .when()
            .post("/objects")                 // POST endpoint
        .then()
            .log().all()                      // Log complete response
            .statusCode(200)                  // Validate status code
            .body("name", equalTo("Dell SuperSonic")); // Validate response body
    }
}
