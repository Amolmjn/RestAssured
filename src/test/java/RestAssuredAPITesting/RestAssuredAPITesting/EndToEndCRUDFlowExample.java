package RestAssuredAPITesting.RestAssuredAPITesting;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class EndToEndCRUDFlowExample {

    @Test
    public void endToEnd_CRUD_Flow_Test() {

        // Step 0: Set Base URI
        RestAssured.baseURI = "https://api.restful-api.dev";

        // ---------------------------------------------------------------------
        // Step 1: CREATE Product (POST) → Extract ID
        // ---------------------------------------------------------------------
        String createRequestBody = "{\n" +
                "  \"name\": \"Apple MacBook Pro 16\",\n" +
                "  \"data\": {\n" +
                "    \"year\": 2019,\n" +
                "    \"price\": 1849.99,\n" +
                "    \"CPU model\": \"Intel Core i9\",\n" +
                "    \"Hard disk size\": \"1 TB\"\n" +
                "  }\n" +
                "}";

        String productId =
                given()
                    .header("Content-Type", "application/json")
                    .body(createRequestBody)
                .when()
                    .post("/objects")
                .then()
                    .statusCode(200)
                    .body("name", equalTo("Apple MacBook Pro 16"))
                    .extract()
                    .path("id");

        // ---------------------------------------------------------------------
        // Step 2: READ Product (GET) → Validate created product by ID
        // ---------------------------------------------------------------------
        given()
        .when()
            .get("/objects/" + productId)
        .then()
            .statusCode(200)
            .body("id", equalTo(productId))
            .body("name", equalTo("Apple MacBook Pro 16"));

        // ---------------------------------------------------------------------
        // Step 3: UPDATE Product (PUT) → Validate update
        // ---------------------------------------------------------------------
        String updateRequestBody = "{\n" +
                "  \"name\": \"Updated MacBook Pro\",\n" +
                "  \"data\": {\n" +
                "    \"year\": 2024,\n" +
                "    \"price\": 2099.99,\n" +
                "    \"CPU model\": \"M3\",\n" +
                "    \"Hard disk size\": \"2 TB\"\n" +
                "  }\n" +
                "}";

        given()
            .header("Content-Type", "application/json")
            .body(updateRequestBody)
        .when()
            .put("/objects/" + productId)
        .then()
            .statusCode(200)
            .body("name", equalTo("Updated MacBook Pro"));

        // ---------------------------------------------------------------------
        // Step 4: DELETE Product → Validate deletion
        // ---------------------------------------------------------------------
        given()
        .when()
            .delete("/objects/" + productId)
        .then()
            .statusCode(anyOf(is(200), is(204)));

        // ---------------------------------------------------------------------
        // Step 5: CONFIRM Product NOT FOUND (GET after DELETE)
        // ---------------------------------------------------------------------
        given()
        .when()
            .get("/objects/" + productId)
        .then()
            .log().all()
            .statusCode(404);
    }
}
