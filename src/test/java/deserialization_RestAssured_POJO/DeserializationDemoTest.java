package deserialization_RestAssured_POJO;

import static io.restassured.RestAssured.*;
import java.util.List;
import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class DeserializationDemoTest {

    @Test
    public void getJobsTest() {

        // Set Base URI
        RestAssured.baseURI = "https://jobs.postmanatwork.com";

        // Call API + Deserialize JSON array -> List<JobData>
     // Step 2: Call GET API and convert JSON → POJO List
        // Here Rest Assured automatically:
        // JSON Array  --->  List<JobData>
        List<JobData> jobs = given()          // prepare request
                                .when()      // when request is sent
                                .get("/jobs") // hit endpoint
                                .then()      
                                .statusCode(200) // validate response code
                               .extract()    
                               .jsonPath()
                               .getList("",JobData.class); // deserialization happens here
                           
                                

        // Print total jobs count
        System.out.println("Total Jobs: " + jobs.size());
        

        // Get first job and print details
        JobData firstJob = jobs.get(0);
        System.out.println("ID: " + firstJob.getId());
        System.out.println("Title: " + firstJob.getTitle());
        System.out.println("Company: " + firstJob.getCompany());
        System.out.println("Location: " + firstJob.getLocation());

        // Loop all job ids
        for (JobData job : jobs) {
            System.out.println(job.getId()+" "+job.getTitle()+" "+job.getCountry()+" "+job.getCompany());
        }
    }
}
