package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PathParameters {
    @Test
    public void getJobWithValidId_Positive() {

        // Step 1: Set the base URI (common part of the API endpoint)
        RestAssured.baseURI = "https://api.restful-api.dev";

        // Step 2: Create and send GET request, then validate the response
        given()                                 // given() – prepare request (no params/body needed)
        .when()                                 // when() – perform HTTP action
            .get("/objects/7")                  // GET request with path parameter value (id = 7)
        .then()                                 // then() – validate response
            .log().all()                        // Log complete response (headers + body)
            .statusCode(200)                    // Validate HTTP status code
            .statusLine("HTTP/1.1 200 OK")      // Validate HTTP status line
            .body("id", equalTo("7"))           // Validate 'id' field in response body
            .body("data.year", equalTo(2019))   // Validate nested field 'year' inside 'data'
            .header("Content-Type", "application/json") // Validate response header
            .time(lessThan(2000L));             // Validate response time is less than 2 seconds
    }
}
