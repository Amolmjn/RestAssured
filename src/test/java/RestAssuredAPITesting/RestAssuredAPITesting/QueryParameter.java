package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class QueryParameter {

	@Test
	public void GetUsingQueryParameter() {

		// Step 1: Set the base URI (common part of the API URL)
		RestAssured.baseURI = "https://jobs.postmanatwork.com/";

		given().queryParam("country", "CA").when().get("/jobs").then().log().all().statusCode(200);

		given().queryParams("country", "US", "location", "Remote").when().get("/jobs").then().log().all()
				.statusCode(200);

	}

}
