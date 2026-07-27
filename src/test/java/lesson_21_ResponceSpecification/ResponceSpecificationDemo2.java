package lesson_21_ResponceSpecification;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;
import static io.restassured.RestAssured.*;

public class ResponceSpecificationDemo2 {

    @Test
    public void ResponceSpecificationTest() {

      
        // Step 1: Create ResponseSpecBuilder
        // Used to define common validations
        ResponseSpecBuilder responseBuilder = new ResponseSpecBuilder();

        // Add expected validations
        responseBuilder
                .expectStatusCode(200)              // status code should be 200
                .expectStatusLine("HTTP/1.1 200 OK") // full status line check
                .expectContentType("application/json"); // response type should be JSON

        // ==============================
        // Step 2: Build ResponseSpecification object
        // This will be reused for multiple requests
        ResponseSpecification responseSpec = responseBuilder.build();


        // ==============================
        // Step 3: Set Base URI (common URL)
        RestAssured.baseURI = "https://jobs.postmanatwork.com";


        // ==========================================================
        // API Call 1 → Get all jobs
        // ==========================================================
        given()                 // prepare request
        .when()
            .get("/jobs")       // send GET request
        .then()
            .spec(responseSpec) // apply all validations from spec
            .log().all();       // print full response


        // ==========================================================
        // API Call 2 → Get jobs for country CA
        // Same spec reused (no duplicate validations)
        // ==========================================================
        given()
            .queryParam("country", "CA") // add query parameter
        .when()
            .get("/jobs")
        .then()
            .spec(responseSpec) // reuse same validations
            .log().all();
    }
}
