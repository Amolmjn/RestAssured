package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;     // for given()
import static org.hamcrest.Matchers.*;           // for notNullValue()

public class ValidateResponseHeader {

    // ---------------- NORMAL WAY ----------------
    @Test
    public void getValidateResponseHeader() {

        // Step 1: Create RequestSpecification object
        RequestSpecification requestSpec = RestAssured.given();

        // Step 2: Set Base URI
        requestSpec.baseUri("https://api.restful-api.dev");

        // Step 3: Set Base Path
        requestSpec.basePath("/objects/7");

        // Step 4: Send GET request
        Response response = requestSpec.get();

        // Step 5: Print specific headers
        System.out.println("Connection Header : " + response.getHeader("Connection"));
        System.out.println("Content-Type Header : " + response.getHeader("Content-Type"));

        // Step 6: Get all headers
        Headers headersList = response.getHeaders();

        // Step 7: Print all headers
        for (Header header : headersList) {
            System.out.println(header.getName() + " : " + header.getValue());
        }
    }

    // ---------------- SHORTCUT / BDD WAY ----------------
    @Test
    public void getValidateResponseHeader_Shortcut() {

        given()
        .when()
            .get("https://api.restful-api.dev/objects/7")
        .then()
            .log().headers()                          // Print all headers
            .statusCode(200)                          // Validate status code
            .header("Content-Type", "application/json") // Validate Content-Type
            .header("Connection", notNullValue());     // Validate Connection header exists
    }
}
