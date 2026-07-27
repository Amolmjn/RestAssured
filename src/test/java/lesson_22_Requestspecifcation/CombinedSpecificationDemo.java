package lesson_22_Requestspecifcation;


import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class CombinedSpecificationDemo {

    @Test
    public void combinedSpecTest() {

        // ===== Request Specification (common request setup) =====
        RequestSpecification requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://jobs.postmanatwork.com")
                .addHeader("Content-Type", "application/json")
                .build();

        // ===== Response Specification (common validations) =====
        ResponseSpecification responseSpec = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType("application/json")
                .build();

        // ===== Use BOTH together =====
        given()
            .spec(requestSpec)     // request setup
        .when()
            .get("/jobs")
        .then()
            .spec(responseSpec)   // response validation
            .log().all();
    }
}
