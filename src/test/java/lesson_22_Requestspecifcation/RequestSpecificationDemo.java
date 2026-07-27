package lesson_22_Requestspecifcation;


import org.testng.annotations.Test;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

public class RequestSpecificationDemo {

    @Test
    public void RequestSpecificationTest() {

        // =========================================
        // Step 1: Create RequestSpecBuilder
        // Used to store common request details
        // =========================================
        RequestSpecBuilder requestBuilder = new RequestSpecBuilder();

        requestBuilder
                .setBaseUri("https://jobs.postmanatwork.com") // base URL
                .setBasePath("/jobs")
                .addHeader("Content-Type", "application/json"); // common header

        // =========================================
        // Step 2: Build RequestSpecification object
        // This will be reused
        // =========================================
        RequestSpecification requestSpec = requestBuilder.build();

        // =================================================
        // API Call 1 → Use request specification
        // =================================================
        given()
            .spec(requestSpec)   // apply common request setup
        .when()
            .get()
        .then()
            .statusCode(200)
            .log().all();

        // =================================================
        // API Call 2 → Same spec reused (no duplicate setup)
        // =================================================
        given()
            .spec(requestSpec)   // reuse same config
            .queryParam("country","CA")
        .when()
            .get()
        .then()
            .statusCode(200)
            .log().all();
    }
}



