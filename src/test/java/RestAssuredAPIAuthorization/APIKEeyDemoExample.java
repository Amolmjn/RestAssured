package RestAssuredAPIAuthorization;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class APIKEeyDemoExample {

    @Test
    public void APIKEeyDemoExampl_Test() {
		
		//https://api.openweathermap.org/data/2.5/weather?q={city name}&appid={API key}
		RestAssured.baseURI = "https://api.openweathermap.org";		
		
//		given()
//		  .queryParam("q", "chandigarh")
//		  .queryParam("appid", "a30894dfd942dc4b711a370746c27116")
//		.when()
//		  .get("/data/2.5/weather")
//		.then()
//		 .log().all()
//		 .statusCode(200);
		
		
		given()
		.header("q","chandigarh")
		.header("appid", "a30894dfd942dc4b711a370746c27116")
		.when()
		  .get("/data/2.5/weather")
		.then()
		 .log().all()
		 .statusCode(200);
	}
}
