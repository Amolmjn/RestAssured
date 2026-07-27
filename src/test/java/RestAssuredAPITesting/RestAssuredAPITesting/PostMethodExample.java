package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostMethodExample {

    @Test
    public void createObject_PostRequest() {

        // Step 1: Set Base URI
        RestAssured.baseURI = "https://api.restful-api.dev";

        // Step 2: Create request body
        String requestBody = "{\r\n"
                + "  \"name\": \"Apple MacBook Pro 17\",\r\n"
                + "  \"data\": {\r\n"
                + "    \"year\": 2020,\r\n"
                + "    \"price\": 1849.99,\r\n"
                + "    \"CPU model\": \"Intel Core i9\",\r\n"
                + "    \"Hard disk size\": \"1 TB\"\r\n"
                + "  }\r\n"
                + "}";

        // Step 3: Send POST request and validate response
        given()
            .header("Content-Type", "application/json") // Set request header
            .body(requestBody)                           // Attach request body
        .when()
            .post("/objects")                            // POST API endpoint
        .then()
            .log().all()                                 // Print full response
            .statusCode(200)                             // Validate status code
            .body("name", equalTo("Apple MacBook Pro 17")) // Validate response body
            .body("data.year", equalTo(2020));            // Validate nested field
    }
}
