package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class FirstPostRequest {

	@Test
	public void getJobsList() {
		
		

		// Step 1: Set the base URI (common part of the API URL)
		RestAssured.baseURI = "https://jobs.postmanatwork.com/";

		// Step 2: given() – define request details (headers, params, body if needed)
		given()
				// Step 3: when() – specify the HTTP action (GET request here)
				.when().get("/jobs") // Step 4: Hit the /jobs endpoint
				// Step 5: then() – validate the response
				.then().log().all() // Step 6: Log complete response (status, headers, body)
				.statusCode(200); // Step 7: Validate HTTP status code is 200 (OK)
	}
}
