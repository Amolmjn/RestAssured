package RestAssuredAPITesting.RestAssuredAPITesting;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PatchMethodExample {
	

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
	
	String UpdatedPathBody = "{\r\n"
			+ "   \"name\": \"Apple MacBook Pro 17 (Updated Name)\"\r\n"
			+ "}";
	
	
	given()
	     .header("Content-type","application/json")		
	     .body(UpdatedPathBody)
    .when()
         .patch("/objects/"+ObjectID)
    .then()
         .log().all()
         .statusCode(200)
         .body("name",equalTo( "Apple MacBook Pro 17 (Updated Name)"));

	}}
