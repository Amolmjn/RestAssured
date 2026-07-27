package RestAssuredAPITesting.RestAssuredAPITesting;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class E2E_Flow_Automation {

    @Test
    public void e2ETest() {

        // Base URI
        RestAssured.baseURI = "https://api.restful-api.dev";

        // Request Body
        String createRequestBody = "{\n" +
                "  \"name\": \"Apple MacBook Pro 20\",\n" +
                "  \"data\": {\n" +
                "    \"year\": 2019,\n" +
                "    \"price\": 1849.99,\n" +
                "    \"CPU model\": \"Intel Core i9\",\n" +
                "    \"Hard disk size\": \"1 TB\"\n" +
                "  }\n" +
                "}";

        // POST - Create Object
        String productID =
                given()
                    .header("Content-Type", "application/json")
                    .body(createRequestBody)
                .when()
                    .post("/objects")
                .then()
                    .assertThat()
                    .statusCode(200)
                    .body("name", equalTo("Apple MacBook Pro 20"))
                    .extract()
                    .path("id");

        // GET - Verify Object
        given()
        .when()
            .get("/objects/" + productID)   // ✅ fixed endpoint (objects)
        .then()
            .assertThat()
            .statusCode(200)
            .body("id", equalTo(productID))
            .body("name", equalTo("Apple MacBook Pro 20"));
        
        // Request Body
        String UpdatedRequestBody = "{\n" +
                "  \"name\": \"Apple MacBook Pro 22\",\n" +
                "  \"data\": {\n" +
                "    \"year\": 2019,\n" +
                "    \"price\": 1849.99,\n" +
                "    \"CPU model\": \"Intel Core i9\",\n" +
                "    \"Hard disk size\": \"1 TB\"\n" +
                "  }\n" +
                "}";  
        
        
        // Put Request - Verify Object
        given()
        .header("Content-Type", "application/json")
        .body(UpdatedRequestBody)
        .when()
            .put("/objects/" + productID)   
        .then()
            .assertThat()
            .statusCode(200)
            .body("id", equalTo(productID))
            .body("name", equalTo("Apple MacBook Pro 22"));  
        
        
        // Put Request - Verify Object
        given()
        .header("Content-Type", "application/json")
        .when()
            .delete("/objects/" + productID)   
        .then()
        .statusCode(200);
        
        
        //Get After the DELETE is the way to confirm Resoruce Deletion - Request - Verify Object
        given()
        .header("Content-Type", "application/json")
        .when()
            .get("/objects/" + productID)   
        .then()
        .statusCode(404);
     
    }	
}