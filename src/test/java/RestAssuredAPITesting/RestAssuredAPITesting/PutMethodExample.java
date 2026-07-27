package RestAssuredAPITesting.RestAssuredAPITesting;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PutMethodExample {

    @Test
    public void updateObject_PutRequest() {

        // Step 1: Set the Base URI for the API
        RestAssured.baseURI = "https://api.restful-api.dev";

        // Step 2: Create request body for POST request
        // This payload is used to create a new object
        String requestBody = "{\r\n"
                + "  \"name\": \"Test MacBook\",\r\n"
                + "  \"data\": {\r\n"
                + "    \"year\": 2023,\r\n"
                + "    \"price\": 1999.99,\r\n"
                + "    \"CPU model\": \"M2\",\r\n"
                + "    \"Hard disk size\": \"1 TB\"\r\n"
                + "  }\r\n"
                + "}";

        // Step 3: Send POST request to create an object
        // Extract the generated object ID from the response
        String objectId =
                given()
                    .header("Content-Type", "application/json") // Set request header
                    .body(requestBody)                           // Attach request body
                .when()
                    .post("/objects")                            // POST request
                .then()
                    .statusCode(200)                              // Validate status code
                    .extract()
                    .path("id");                                  // Extract 'id' from response

        // Step 4: Create request body for PUT request
        // This payload will completely replace the existing object
        String updateBody = "{\r\n"
                + "  \"name\": \"Updated MacBook\",\r\n"
                + "  \"data\": {\r\n"
                + "    \"year\": 2024,\r\n"
                + "    \"price\": 2099.99,\r\n"
                + "    \"CPU model\": \"M3\",\r\n"
                + "    \"Hard disk size\": \"2 TB\",\r\n"
                + "    \"color\": \"silver\"\r\n"
                + "  }\r\n"
                + "}";

        // Step 5: Send PUT request to update the created object
        // Object ID is passed in the endpoint
        given()
            .header("Content-Type", "application/json")           // Set request header
            .body(updateBody)                                     // Attach updated payload
        .when()
            .put("/objects/" + objectId)                          // PUT request with ID
        .then()
            .log().all()                                          // Log full response
            .statusCode(200);                                     // Validate success response
    }
}
