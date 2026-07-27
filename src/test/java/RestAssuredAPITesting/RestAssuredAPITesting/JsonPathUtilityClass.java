package RestAssuredAPITesting.RestAssuredAPITesting;

import static io.restassured.RestAssured.given;
import java.util.List;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class JsonPathUtilityClass {

    @Test
    public void jsonPathTest() {

        // JsonPath is a utility class used to extract and parse JSON data
        // from API responses in REST Assured

        // Setting the base URI for the REST API
        RestAssured.baseURI = "https://api.restful-api.dev";

        // Sending GET request and storing the response as String
        String response =
                given()                     // Specify request details
                .when()                     // Trigger the request
                    .get("/objects")        // Endpoint
                .then()                     // Validate response
                    .statusCode(200)        // Verify HTTP status code
                    .extract()              // Extract response
                    .asString();             // Convert response to String

        // Creating JsonPath object to parse JSON response
        JsonPath jpath = new JsonPath(response);

        // Fetching the name of the 4th object from the JSON array
        // Since root element is an array, index starts from 0
        System.out.println(jpath.getString("[3].name"));

        // Fetching the color of the 1st object from nested JSON data
        System.out.println(jpath.getString("[0].data.color"));

        // Fetching the price of the 3rd object from nested JSON data
        System.out.println(jpath.getFloat("[3].data.price"));
        
        // 7. Get all names from JSON array
        List<String> allNames = jpath.getList("name");
        System.out.println("All Object Names: " + allNames);

        // ---------------- LOOP CONCEPT ----------------

        // 8. Loop through all object names
        System.out.println("Looping through names:");
        for (int i = 0; i < allNames.size(); i++) {
            System.out.println(i + " -> " + allNames.get(i));
        }
        
     
    }
}
