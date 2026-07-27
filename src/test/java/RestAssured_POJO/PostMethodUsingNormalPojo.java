package RestAssured_POJO;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import java.util.ArrayList;
import java.util.List;

public class PostMethodUsingNormalPojo {

    @Test
    public void createUserWithBearerTokenTest() {
        
        // Base URI of the API
        RestAssured.baseURI = "https://gorest.co.in";

        // Bearer Token (should be externalized in real projects)
        String bearerToken = "408aefaa52dd37e15424e978e3f404d5b260b924a0eb5d4a0244ec89c20820a1";

        // Create first user
        userData_Pojo user1 = new userData_Pojo();
        user1.setName("Amol Mahajan");
        user1.setGender("male");
        user1.setEmail("amolmjn123457@gmail.com");
        user1.setStatus("active");
        
        // Create second user
        userData_Pojo user2 = new userData_Pojo();
        user2.setName("Yuvansh Mahajan");
        user2.setGender("male");
        user2.setEmail("yuvansh12356@gmail.com");
        user2.setStatus("active");
        
    
        
        List<userData_Pojo> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);
        
        for( userData_Pojo ud  : users) {

        // Send POST request for user1 & User2 
        given()
            .contentType("application/json")
            .accept("application/json")
            .header("Authorization", "Bearer " + bearerToken)
            .body(ud)
        .when()
            .post("/public/v2/users")
        .then()
        .log().all().statusCode(201);
        }
      
    }
}
