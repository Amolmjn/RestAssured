package deserialization_RestAssured_POJO;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class  DeserializationDemoTest2{

	@Test
	public void getJobsTest2() {

		// Set Base URI
		RestAssured.baseURI = "https://jobs.postmanatwork.com";

		// Call API + Deserialize JSON array -> List<JobData>
		// Step 2: Call GET API and convert JSON → POJO List
		
		JobData[] joblist = 
		given()
		.when().get("/jobs")
		.then()
		.statusCode(200).log().all().extract().as(JobData[].class);
		
		int Lenght =joblist.length;
		System.out.println(Lenght);
		
		System.out.println(joblist[23].getId());
			
		
	}
}
