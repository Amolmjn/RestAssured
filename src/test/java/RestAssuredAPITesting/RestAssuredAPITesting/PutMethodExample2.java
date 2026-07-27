package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PutMethodExample2 {

	@Test
	public void updateObject_PutRequest2() {
		// Step 1: Set Base URI
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		String body = "{\r\n"
				+ "   \"name\": \"Apple MacBook Pro 16\",\r\n"
				+ "   \"data\": {\r\n"
				+ "      \"year\": 2019,\r\n"
				+ "      \"price\": 1849.99,\r\n"
				+ "      \"CPU model\": \"Intel Core i9\",\r\n"
				+ "      \"Hard disk size\": \"1 TB\"\r\n"
				+ "   }\r\n"
				+ "}";
		
	String ObjectID = 	
	given()
		.header("Content-type","application/json")		
		.body(body)
	.when()
	    .post("/objects")
	.then()
	    .log().all()
	    .statusCode(200)
	    .body("name", equalTo("Apple MacBook Pro 16"))
	    .extract()
	    .path("id");
	
	
	
	String Updatedbody = "{\r\n"
			+ "   \"name\": \"Samsung ZFold 2 light\",\r\n"
			+ "   \"data\": {\r\n"
			+ "      \"year\": 2025,\r\n"
			+ "      \"price\": 1849.99,\r\n"
			+ "      \"CPU model\": \"OctaCore Core i9\",\r\n"
			+ "      \"Hard disk size\": \"1 TB\"\r\n"
			+ "   }\r\n"
			+ "}";
	    
	given()
	     .header("Content-type","application/json")		
	     .body(Updatedbody)
   .when()
         .put("/objects/"+ObjectID)
   .then()
         .log().all()
         .statusCode(200)
         .body("name", equalTo("Samsung ZFold 2 light"));
	
	}
}