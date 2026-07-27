package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeleteMethodExample {

    @Test
    public void deleteObject_DeleteRequest() {

        // Step 1: Set the Base URI of the API
        RestAssured.baseURI = "https://api.restful-api.dev";

        // Step 2: Create request body to create a new object (POST)
        String requestBody = "{\r\n"
                + "  \"name\": \"Apple MacBook Pro 16\",\r\n"
                + "  \"data\": {\r\n"
                + "    \"year\": 2019,\r\n"
                + "    \"price\": 1849.99,\r\n"
                + "    \"CPU model\": \"Intel Core i9\",\r\n"
                + "    \"Hard disk size\": \"1 TB\"\r\n"
                + "  }\r\n"
                + "}";

        // Step 3: Send POST request to create object
        // Extract the generated object ID from response
        String objectId =
                given()
                    .header("Content-Type", "application/json")   // Set request header
                    .body(requestBody)                             // Attach request body
                .when()
                    .post("/objects")                              // POST request
                .then()
                    .statusCode(200)                                // Validate status code
                    .body("name", equalTo("Apple MacBook Pro 16"))  // Validate response data
                    .extract()
                    .path("id");                                    // Extract ID

        // Step 4: Send DELETE request using extracted object ID
        given()
        .when()
            .delete("/objects/" + objectId)                         // DELETE request
        .then()
            .log().all()                                            // Log response
            .statusCode(200);                                       // Validate delete success
        
        //Validate using GET after DELETE (REAL-TIME WAY)
        given()
        .when()
            .get("/objects/" + objectId)
        .then()
            .statusCode(404);
    }
}
