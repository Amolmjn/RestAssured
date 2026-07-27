package RestAssured_POJO;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostMethodUsingNormalNestedPojo {

    @Test
    public void createObject_PostRequest() {
    	
    	Data d = new Data();
    	d.setYear(2019);
    	d.setPrice(1849.99);
    	d.setCpuModel("Intel GhantaCore Processor i9");
    	d.setHardDiskSize("1 TB");
    	
    	
    	Product product  = new Product();
    	product.setName("Apple MacBook Pro 17 18 19");
    	product.setData(d);

        // Step 1: Set Base URI
        RestAssured.baseURI = "https://api.restful-api.dev";
        

//        // Step 2: Create request body
//        String requestBody = "{\r\n"
//                + "  \"name\": \"Apple MacBook Pro 17\",\r\n"
//                + "  \"data\": {\r\n"
//                + "    \"year\": 2020,\r\n"
//                + "    \"price\": 1849.99,\r\n"
//                + "    \"CPU model\": \"Intel Core i9\",\r\n"
//                + "    \"Hard disk size\": \"1 TB\"\r\n"
//                + "  }\r\n"
//                + "}";

        // Step 3: Send POST request and validate response
        given()
            .header("Content-Type", "application/json") // Set request header
            .body(product)                           // Attach request body
        .when()
            .post("/objects")                            // POST API endpoint
        .then()
            .log().all()                                 // Print full response
            .statusCode(200)                             // Validate status code
            .body("name", equalTo("Apple MacBook Pro 17 18 19")) // Validate response body
            .body("data.year", equalTo(2019));            // Validate nested field
    }
}
